package ganymedes01.etfuturum.compat;

import com.cardinalstar.cubicchunks.world.ICubicWorld;
import com.cardinalstar.cubicchunks.world.cube.ICubeProvider;
import cpw.mods.fml.common.Loader;
import net.minecraft.world.World;

public final class CubicHeightBounds {

	private CubicHeightBounds() {}

	public static boolean contains(World world, long minY, long maxY, boolean vanillaResult) {
		if (minY < Integer.MIN_VALUE || maxY > Integer.MAX_VALUE || minY > maxY)
			return false;
		if (Loader.isModLoaded("cubicchunks"))
			return CubicBounds.contains(world, (int) minY, (int) maxY, vanillaResult);
		return vanillaResult;
	}

	public static boolean isCubicWorld(World world) {
		return Loader.isModLoaded("cubicchunks") && CubicBounds.isCubicWorld(world);
	}

	public static boolean isLoaded(World world, int x, int y, int z) {
		return Loader.isModLoaded("cubicchunks") && CubicBounds.isLoaded(world, x, y, z);
	}

	private static final class CubicBounds {
		private static boolean isCubicWorld(World world) {
			return world.getChunkProvider() instanceof ICubeProvider;
		}

		private static boolean isLoaded(World world, int x, int y, int z) {
			if (!(world.getChunkProvider() instanceof ICubeProvider))
				return false;
			ICubicWorld cubic = (ICubicWorld) world;
			return y >= cubic.getMinHeight() && y < cubic.getMaxHeight()
					&& world.checkChunksExist(x, y, z, x, y, z) && world.blockExists(x, y, z);
		}

		private static boolean contains(World world, int minY, int maxY, boolean vanillaResult) {
			if (world.getChunkProvider() instanceof ICubeProvider) {
				ICubicWorld cubic = (ICubicWorld) world;
				return minY >= cubic.getMinHeight() && maxY < cubic.getMaxHeight();
			}
			return vanillaResult;
		}
	}
}
