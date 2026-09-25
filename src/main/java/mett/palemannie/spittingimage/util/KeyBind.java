package mett.palemannie.spittingimage.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class KeyBind {public static final String KEY_CATEGORY_SPITTINGIMAGE = "spittingimage";
    public static final String KEY_SPITTING = "spittingimage.key.spit";

    public static final KeyMapping SPIT_KEY = new KeyMapping(
            KEY_SPITTING,
            InputConstants.KEY_COMMA,
            KeyMapping.Category.register(Identifier.parse(KEY_CATEGORY_SPITTINGIMAGE)));
}
