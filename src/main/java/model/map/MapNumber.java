package model.map;

import java.util.Set;

public enum MapNumber {
    MAP1("maps/map1.png", Set.of(0x000000, 0x1680DA, 0x116EBD)),
    MAP2("maps/map2.png", Set.of(0xFFFFFF, 0xBABABA, 0x292929, 0x343232, 0x9D9D9D, 0x434343)),
    MAP3("maps/map3.png", Set.of(0x000000));

    private final String resourcePath;
    private final Set<Integer> forbiddenRgb;

    MapNumber(String resourcePath, Set<Integer> forbiddenRgb) {
        this.resourcePath = resourcePath;
        this.forbiddenRgb = forbiddenRgb;
    }

    public String getResourcePath() {return resourcePath;}
    public Set<Integer> getForbiddenRgb() {return forbiddenRgb;}
}
