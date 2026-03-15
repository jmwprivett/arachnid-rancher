package net.mcreator.arachnidrancherrebuilt.entity;

import com.nyfaria.awcapi.ClimberHelper;
import com.nyfaria.awcapi.entity.IAdvancedClimber;
import com.nyfaria.awcapi.entity.movement.ClimberPathNavigator;
import com.nyfaria.nyfsspiders.common.ModTags;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.phys.Vec3;

public interface NyfClimberSpider extends IAdvancedClimber {
   @Override
   default Mob asMob() {
      return (Mob)this;
   }

   @SuppressWarnings({"rawtypes", "unchecked"})
   default PathNavigation createClimberNavigation(Level level) {
      ClimberPathNavigator navigation = new ClimberPathNavigator((Mob & IAdvancedClimber)this.asMob(), level, false);
      navigation.setCanFloat(true);
      return navigation;
   }

   default void initializeClimber() {
      ClimberHelper.initClimber((Mob & IAdvancedClimber)this.asMob());
   }

   default void tickClimber() {
      ClimberHelper.tickClimber(this);
   }

   default void livingTickClimber() {
      ClimberHelper.livingTickClimber(this);
   }

   default boolean handleClimberTravel(Vec3 direction) {
      return ClimberHelper.handleTravel(this, direction);
   }

   default void postClimberTravel(Vec3 direction) {
      ClimberHelper.postTravel(this, direction);
   }

   default boolean handleClimberJump() {
      return ClimberHelper.handleJump(this);
   }

   default void handleClimberMove(MoverType type, Vec3 movement, boolean preMove) {
      ClimberHelper.handleMove(this, type, movement, preMove);
   }

   default BlockPos adjustClimberOnPos(BlockPos pos) {
      return ClimberHelper.getAdjustedOnPosition(this, pos);
   }

   default void saveClimberData(CompoundTag tag) {
      if (this.getClimberComponent() != null) {
         this.getClimberComponent().writeToNbt(tag);
      }
   }

   default void readClimberData(CompoundTag tag) {
      if (this.getClimberComponent() != null) {
         this.getClimberComponent().readFromNbt(tag);
      }
   }

   @Override
   default float getMovementSpeed() {
      return (float)this.asMob().getAttributeValue(Attributes.MOVEMENT_SPEED);
   }

   @Override
   default float getBlockSlipperiness(BlockPos pos) {
      BlockState state = this.asMob().level().getBlockState(pos);
      float slipperiness = state.getBlock().getFriction() * 0.91F;
      if (state.is(ModTags.NON_CLIMBABLE)) {
         slipperiness = 1.0F - (1.0F - slipperiness) * 0.25F;
      }

      return slipperiness;
   }

   @Override
   default boolean canClimbOnBlock(BlockState state, BlockPos pos) {
      return !state.is(ModTags.NON_CLIMBABLE);
   }

   @Override
   default boolean shouldTrackPathingTargets() {
      return false;
   }

   @Override
   default Direction getGroundSide() {
      return this.getClimberComponent().getGroundSide();
   }

   @Override
   default void onPathingObstructed(Direction direction) {
   }

   @Override
   default int getMaxStuckCheckTicks() {
      return 40;
   }

   @Override
   default float getBridgePathingMalus(Mob mob, BlockPos pos, Node node) {
      return -1.0F;
   }

   @Override
   default float getPathingMalus(
      BlockGetter world, Mob mob, BlockPathTypes pathType, BlockPos pos, Vec3i offset, Predicate<Direction> canPathThrough
   ) {
      if (offset.getY() != 0) {
         boolean canClimb = false;
         MutableBlockPos mutablePos = new MutableBlockPos();

         for (Direction direction : Direction.values()) {
            if (canPathThrough.test(direction)) {
               mutablePos.set(pos.getX() + direction.getStepX(), pos.getY() + direction.getStepY(), pos.getZ() + direction.getStepZ());
               BlockState state = world.getBlockState(mutablePos);
               if (this.canClimbOnBlock(state, mutablePos)) {
                  canClimb = true;
                  break;
               }
            }
         }

         if (!canClimb) {
            return -1.0F;
         }
      }

      return mob.getPathfindingMalus(pathType);
   }

   @Override
   default void pathFinderCleanup() {
   }
}
