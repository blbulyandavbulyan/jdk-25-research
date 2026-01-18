package challanges.patternmatching.forswitch.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import challanges.patternmatching.forswitch.entity.equipment.equipment.Armor;

public class Zombie extends Entity {
    private final List<Armor> armorList = new ArrayList<>();

    @Override
    public EntityType getType() {
        return EntityType.ZOMBIE;
    }

    public void addArmor(Armor armor) {
        this.armorList.add(armor);
    }

    public List<Armor> getArmorList() {
        return Collections.unmodifiableList(armorList);
    }
}
