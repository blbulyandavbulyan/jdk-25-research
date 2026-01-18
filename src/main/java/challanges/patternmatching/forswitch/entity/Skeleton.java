package challanges.patternmatching.forswitch.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import challanges.patternmatching.forswitch.entity.equipment.equipment.Armor;

public class Skeleton extends Entity {
    private final List<Armor> armorList = new ArrayList<>();

    @Override
    public EntityType getType() {
        return EntityType.SKELETON;
    }

    public void addArmor(Armor armor) {
        this.armorList.add(armor);
    }

    public List<Armor> getArmorList() {
        return Collections.unmodifiableList(armorList);
    }
}
