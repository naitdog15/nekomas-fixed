package net.greenjab.nekomasfixed.target_access_class;

import java.util.List;

public interface DecoratedPotAccess {
    int BACK = 0;
    int LEFT = 1;
    int RIGHT = 2;
    int FRONT = 3;

    boolean nekomasfixed$getSherdGlow(int index);

    void nekomasfixed$setSherdGlow(int index, boolean glowing);

    List<Boolean> nekomasfixed$getSherdGlows();
}
