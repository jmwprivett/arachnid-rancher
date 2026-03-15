package net.mcreator.arachnidrancherrebuilt.entity;

import com.nyfaria.awcapi.entity.ClimberComponent;
import com.nyfaria.nyfsspiders.common.entity.goal.BetterLeapAtTargetGoal;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModEntities;
import net.minecraft.commands.arguments.EntityAnchorArgument.Anchor;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages.SpawnEntity;
import net.minecraftforge.registries.ForgeRegistries;

public class RidingSpiderEntity extends PathfinderMob implements NyfClimberSpider {
   private final ClimberComponent arachnidrancher$climberComponent;

   public RidingSpiderEntity(SpawnEntity packet, Level world) {
      this((EntityType<RidingSpiderEntity>)ArachnidRancherRebuilt19ModEntities.RIDING_SPIDER.get(), world);
   }

   public RidingSpiderEntity(EntityType<RidingSpiderEntity> type, Level world) {
      super(type, world);
      this.xpReward = 0;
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
      this.targetSelector.addGoal(2, new HurtByTargetGoal(this, new Class[0]));
      this.goalSelector.addGoal(3, new BetterLeapAtTargetGoal<>(this, 0.4F));
      this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.2, false) {
         protected double getAttackReachSqr(LivingEntity entity) {
            return this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth();
         }
      });
      this.goalSelector.addGoal(5, new TemptGoal(this, 1.0, Ingredient.of(new ItemLike[]{Blocks.DARK_OAK_LEAVES.asItem()}), false));
      this.goalSelector.addGoal(6, new RandomStrollGoal(this, 1.0));
      this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
      this.goalSelector.addGoal(8, new FloatGoal(this));
   }

   public MobType getMobType() {
      return MobType.ARTHROPOD;
   }

   public boolean removeWhenFarAway(double distanceToClosestPlayer) {
      return false;
   }

   protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHitIn) {
      super.dropCustomDeathLoot(source, looting, recentlyHitIn);
      this.spawnAtLocation(new ItemStack(Items.SADDLE));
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

   public boolean hurt(DamageSource source, float amount) {
      return source.is(DamageTypes.IN_WALL) ? false : super.hurt(source, amount);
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
      super.mobInteract(sourceentity, hand);
      sourceentity.startRiding(this);
      return retval;
   }

   public void travel(Vec3 dir) {
      Entity entity = this.getPassengers().isEmpty() ? null : (Entity)this.getPassengers().get(0);
      if (this.isVehicle()) {
         this.setYRot(entity.getYRot());
         this.yRotO = this.getYRot();
         this.setXRot(entity.getXRot() * 0.5F);
         this.setRot(this.getYRot(), this.getXRot());
         this.yBodyRot = entity.getYRot();
         this.yHeadRot = entity.getYRot();
         if (entity instanceof LivingEntity passenger) {
            this.setSpeed((float)this.getAttributeValue(Attributes.MOVEMENT_SPEED));
            float forward = passenger.zza;
            float strafe = passenger.xxa;
            Vec3 controlledDirection = new Vec3(strafe, 0.0, forward);
            if (!this.handleClimberTravel(controlledDirection)) {
               super.travel(controlledDirection);
            }

            this.postClimberTravel(controlledDirection);
         }
      } else {
         if (!this.handleClimberTravel(dir)) {
            super.travel(dir);
         }

         this.postClimberTravel(dir);
      }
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
      builder = builder.add(Attributes.MAX_HEALTH, 10.0);
      builder = builder.add(Attributes.ARMOR, 0.0);
      builder = builder.add(Attributes.ATTACK_DAMAGE, 3.0);
      return builder.add(Attributes.FOLLOW_RANGE, 16.0);
   }
}


