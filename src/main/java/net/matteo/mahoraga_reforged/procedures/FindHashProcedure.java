package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.capabilities.Variables;

import net.minecraft.world.entity.Entity;

public class FindHashProcedure {
    public static double execute(Entity entity) {
        if (entity == null) {
            return 0.0F;
        } else {
            double index = 0.0F;
            index = (double)-1.0F;
          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).searchtext.contains(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).searchtarget)) {
                index = 0.0F;

                for(int index0 = 0; index0 < entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).searchtext.length(); ++index0) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).searchtarget.equals(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).searchtext.substring((int)index, (int)(index + (double)entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).searchtarget.length())))) {
                        return index;
                    }

                    ++index;
                }
            }

            return index;
        }
    }
}