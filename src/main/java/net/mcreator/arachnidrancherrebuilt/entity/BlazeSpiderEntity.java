package net.mcreator.arachnidrancherrebuilt.entity;

import com.nyfaria.awcapi.entity.ClimberComponent;
import com.nyfaria.nyfsspiders.common.entity.goal.BetterLeapAtTargetGoal;
import java.util.List;
import javax.annotation.Nullable;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModEntities;
import net.mcreator.arachnidrancherrebuilt.procedures.BlazeSpiderOnInitialEntitySpawnProcedure;
import net.mcreator.arachnidrancherrebuilt.procedures.FollowCheckProcedure;
import net.mcreator.arachnidrancherrebuilt.procedures.FollowToggleProcedure;
import net.minecraft.commands.arguments.EntityAnchorArgument.Anchor;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages.SpawnEntity;
import net.minecraftforge.registries.ForgeRegistries;

public class BlazeSpiderEntity extends TamableAnimal implements NyfClimberSpider {
   private final ClimberComponent arachnidrancher$climberComponent;

   public BlazeSpiderEntity(SpawnEntity packet, Level world) {
      this((EntityType<BlazeSpiderEntity>)ArachnidRancherRebuilt19ModEntities.BLAZE_SPIDER.get(), world);
   }

   public BlazeSpiderEntity(EntityType<BlazeSpiderEntity> type, Level world) {
      super(type, world);
      this.xpReward = 10;
      this.setNoAi(false);
      this.setPersistenceRequired();
      this.arachnidrancher$climberComponent = new ClimberComponent(this);
      this.initializeClimber();
   }

   public Packet<ClientGamePacketListener> getAddEntityPacket() {
      return NetworkHooks.getEntitySpawningPacket(this);
   }

   public ClimberComponent getClimberComponent() {
      return this.arachnidrancher$climberComponent;
   }

   protected PathNavigation createNavigation(Level level) {
      return this.createClimberNavigation(level);
   }

   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
      this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
      this.goalSelector.addGoal(3, new BetterLeapAtTargetGoal<>(this, 0.4F));
      this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.2, false) {
         protected double getAttackReachSqr(LivingEntity entity) {
            return this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth();
         }
      });
      this.targetSelector.addGoal(5, new HurtByTargetGoal(this, new Class[0]).setAlertOthers(new Class[0]));
      this.goalSelector.addGoal(6, new FollowOwnerGoal(this, 1.0, 10.0F, 2.0F, false) {
         public boolean canUse() {
            double x = BlazeSpiderEntity.this.getX();
            double y = BlazeSpiderEntity.this.getY();
            double z = BlazeSpiderEntity.this.getZ();
            Entity entity = BlazeSpiderEntity.this;
            Level world = BlazeSpiderEntity.this.level();
            return super.canUse() && FollowCheckProcedure.execute(entity);
         }
      });
      this.goalSelector.addGoal(7, new TemptGoal(this, 1.0, Ingredient.of(new ItemLike[]{Items.BLAZE_POWDER}), false));
      this.goalSelector.addGoal(8, new RandomStrollGoal(this, 1.0));
      this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
      this.goalSelector.addGoal(10, new FloatGoal(this));
   }

   public MobType getMobType() {
      return MobType.ARTHROPOD;
   }

   public boolean removeWhenFarAway(double distanceToClosestPlayer) {
      return false;
   }

   protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHitIn) {
      super.dropCustomDeathLoot(source, looting, recentlyHitIn);
      this.spawnAtLocation(new ItemStack(Items.BLAZE_ROD));
   }

   public SoundEvent getAmbientSound() {
      return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.ambient"));
   }

   public void playStepSound(BlockPos pos, BlockState blockIn) {
      this.playSound((SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.step")), 0.15F, 1.0F);
   }

   public SoundEvent getHurtSound(DamageSource ds) {
      return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.hurt"));
   }

   public SoundEvent getDeathSound() {
      return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.death"));
   }

   public SpawnGroupData finalizeSpawn(
      ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag
   ) {
      SpawnGroupData retval = super.finalizeSpawn(world, difficulty, reason, livingdata, tag);
      BlazeSpiderOnInitialEntitySpawnProcedure.execute(this);
      return retval;
   }

   public void tick() {
      super.tick();
      this.tickClimber();
   }

   public void aiStep() {
      this.livingTickClimber();
      super.aiStep();
   }

   public void move(MoverType type, Vec3 movement) {
      this.handleClimberMove(type, movement, true);
      super.move(type, movement);
      this.handleClimberMove(type, movement, false);
   }

   public BlockPos getOnPos() {
      return this.adjustClimberOnPos(super.getOnPos());
   }

   public void travel(Vec3 direction) {
      if (!this.handleClimberTravel(direction)) {
         super.travel(direction);
      }

      this.postClimberTravel(direction);
   }

   public void jumpFromGround() {
      if (!this.handleClimberJump()) {
         super.jumpFromGround();
      }
   }

   public boolean onClimbable() {
      return false;
   }

   public void lookAt(Anchor anchor, Vec3 target) {
      Vec3 localTarget = target.subtract(this.position());
      localTarget = this.getOrientation().getLocal(localTarget);
      super.lookAt(anchor, this.position().add(localTarget));
   }

   public void addAdditionalSaveData(CompoundTag tag) {
      super.addAdditionalSaveData(tag);
      this.saveClimberData(tag);
   }

   public void readAdditionalSaveData(CompoundTag tag) {
      super.readAdditionalSaveData(tag);
      this.readClimberData(tag);
   }

   public InteractionResult mobInteract(Player sourceentity, InteractionHand hand) {
      ItemStack itemstack = sourceentity.getItemInHand(hand);
      InteractionResult retval = InteractionResult.sidedSuccess(this.level().isClientSide());
      Item item = itemstack.getItem();
      if (itemstack.getItem() instanceof SpawnEggItem) {
         retval = super.mobInteract(sourceentity, hand);
      } else if (this.level().isClientSide()) {
         retval = (!this.isTame() || !this.isOwnedBy(sourceentity)) && !this.isFood(itemstack)
            ? InteractionResult.PASS
            : InteractionResult.sidedSuccess(this.level().isClientSide());
      } else if (this.isTame()) {
         if (this.isOwnedBy(sourceentity)) {
            if (item.isEdible() && this.isFood(itemstack) && this.getHealth() < this.getMaxHealth()) {
               this.usePlayerItem(sourceentity, hand, itemstack);
               this.heal(item.getFoodProperties().getNutrition());
               retval = InteractionResult.sidedSuccess(this.level().isClientSide());
            } else if (this.isFood(itemstack) && this.getHealth() < this.getMaxHealth()) {
               this.usePlayerItem(sourceentity, hand, itemstack);
               this.heal(4.0F);
               retval = InteractionResult.sidedSuccess(this.level().isClientSide());
            } else {
               retval = super.mobInteract(sourceentity, hand);
            }
         }
      } else if (this.isFood(itemstack)) {
         this.usePlayerItem(sourceentity, hand, itemstack);
         if (this.random.nextInt(3) == 0 && !ForgeEventFactory.onAnimalTame(this, sourceentity)) {
            this.tame(sourceentity);
            this.level().broadcastEntityEvent(this, (byte)7);
         } else {
            this.level().broadcastEntityEvent(this, (byte)6);
         }

         this.setPersistenceRequired();
         retval = InteractionResult.sidedSuccess(this.level().isClientSide());
      } else {
         retval = super.mobInteract(sourceentity, hand);
         if (retval == InteractionResult.SUCCESS || retval == InteractionResult.CONSUME) {
            this.setPersistenceRequired();
         }
      }

      double x = this.getX();
      double y = this.getY();
      double z = this.getZ();
      Level world = this.level();
      FollowToggleProcedure.execute(this, sourceentity);
      return retval;
   }

   public AgeableMob getBreedOffspring(ServerLevel serverWorld, AgeableMob ageable) {
      BlazeSpiderEntity retval = (BlazeSpiderEntity)((EntityType)ArachnidRancherRebuilt19ModEntities.BLAZE_SPIDER.get()).create(serverWorld);
      retval.finalizeSpawn(serverWorld, serverWorld.getCurrentDifficultyAt(retval.blockPosition()), MobSpawnType.BREEDING, null, null);
      return retval;
   }

   public boolean isFood(ItemStack stack) {
      return List.of().contains(stack.getItem());
   }

   public void setLerpYRot(Float yRot) {
      this.lerpYRot = yRot == null ? 0.0 : (double)yRot;
   }

   public void setLerpXRot(Float xRot) {
      this.lerpXRot = xRot == null ? 0.0 : (double)xRot;
   }

   public void setLerpYHeadRot(Float yHeadRot) {
   }

   public void setLerpHeadSteps(int headSteps) {
      this.lerpHeadSteps = headSteps;
   }

   public static void init() {
   }

   public static Builder createAttributes() {
      Builder builder = Mob.createMobAttributes();
      builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
      builder = builder.add(Attributes.MAX_HEALTH, 20.0);
      builder = builder.add(Attributes.ARMOR, 0.0);
      builder = builder.add(Attributes.ATTACK_DAMAGE, 5.0);
      return builder.add(Attributes.FOLLOW_RANGE, 16.0);
   }
}


