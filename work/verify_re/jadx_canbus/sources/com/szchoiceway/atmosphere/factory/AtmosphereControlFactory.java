package com.szchoiceway.atmosphere.factory;

import com.szchoiceway.atmosphere.control.ClassicAtmosphereControllor;
import com.szchoiceway.atmosphere.control.Color10AtmosphereControllor;
import com.szchoiceway.atmosphere.control.Color7AtmosphereControllor;
import com.szchoiceway.atmosphere.control.Color8AtmosphereControllor;
import com.szchoiceway.atmosphere.control.Color9AtmosphereControllor;
import com.szchoiceway.atmosphere.control.DynamicRedAtmosphereControllor;
import com.szchoiceway.atmosphere.control.JungleAtmosphereControllor;
import com.szchoiceway.atmosphere.control.PurPleAtmosphereControllor;
import com.szchoiceway.atmosphere.control.SeaBlueAtmosphereControllor;
import com.szchoiceway.atmosphere.control.SunOrangeAtmosphereControllor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AtmosphereControlFactory {
    public static final int CLASSIC_TYPE = 1;
    public static final int Color_10 = 10;
    public static final int Color_7 = 7;
    public static final int Color_8 = 8;
    public static final int Color_9 = 9;
    public static final int DYNAMIC_RED_TYPE = 2;
    public static final int JUNGLE_TYPE = 6;
    public static final int PURPLE_TYPE = 5;
    public static final int SEA_BLUE_TYPE = 4;
    public static final int SUN_ORANGE_TYPE = 3;
    private static AtmosphereControlFactory instance;
    private Map<Integer, AtmosphereControllor> atmosphereMap = new HashMap();

    public static synchronized AtmosphereControlFactory getInstance() {
        if (instance == null) {
            instance = new AtmosphereControlFactory();
        }
        return instance;
    }

    private AtmosphereControlFactory() {
    }

    public AtmosphereControllor getAtmosphereControllor(int pageType) {
        AtmosphereControllor classicAtmosphereControllor = this.atmosphereMap.get(Integer.valueOf(pageType));
        if (classicAtmosphereControllor != null) {
            return classicAtmosphereControllor;
        }
        switch (pageType) {
            case 1:
                classicAtmosphereControllor = new ClassicAtmosphereControllor();
                break;
            case 2:
                classicAtmosphereControllor = new DynamicRedAtmosphereControllor();
                break;
            case 3:
                classicAtmosphereControllor = new SunOrangeAtmosphereControllor();
                break;
            case 4:
                classicAtmosphereControllor = new SeaBlueAtmosphereControllor();
                break;
            case 5:
                classicAtmosphereControllor = new JungleAtmosphereControllor();
                break;
            case 6:
                classicAtmosphereControllor = new PurPleAtmosphereControllor();
                break;
            case 7:
                classicAtmosphereControllor = new Color7AtmosphereControllor();
                break;
            case 8:
                classicAtmosphereControllor = new Color8AtmosphereControllor();
                break;
            case 9:
                classicAtmosphereControllor = new Color9AtmosphereControllor();
                break;
            case 10:
                classicAtmosphereControllor = new Color10AtmosphereControllor();
                break;
        }
        this.atmosphereMap.put(Integer.valueOf(pageType), classicAtmosphereControllor);
        return classicAtmosphereControllor;
    }
}
