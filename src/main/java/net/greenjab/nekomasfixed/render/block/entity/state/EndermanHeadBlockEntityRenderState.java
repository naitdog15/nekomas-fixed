package net.greenjab.nekomasfixed.render.block.entity.state;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Direction;

public class EndermanHeadBlockEntityRenderState extends BlockEntityRenderState {
	public Direction facing = Direction.NORTH;
	public float yaw;
	public boolean wall;
	public boolean powered;
}
