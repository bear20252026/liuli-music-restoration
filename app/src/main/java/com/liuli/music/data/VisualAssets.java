/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.VisualAssets
 */
package com.liuli.music.data;

import C3.l;
import android.app.Application;
import com.liuli.music.R;
import i3.ServiceLocator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class VisualAssets {
    public static final VisualAssets INSTANCE = new VisualAssets();
    private static final int[] allBanners = {R.drawable.bg_default_night, R.drawable.bg_default_dawn, R.drawable.bg_default_sakura, R.drawable.bg_default_bear};
    private static final List<o3.j> profilePairs = AbstractC1307o.W(new o3.j(Integer.valueOf(R.drawable.bg_profile_night_1), Integer.valueOf(R.drawable.bg_profile_night_2)), new o3.j(Integer.valueOf(R.drawable.bg_profile_dawn_1), Integer.valueOf(R.drawable.bg_profile_dawn_2)), new o3.j(Integer.valueOf(R.drawable.bg_profile_sakura_1), Integer.valueOf(R.drawable.bg_profile_sakura_2)), new o3.j(Integer.valueOf(R.drawable.bg_profile_bear_1), Integer.valueOf(R.drawable.bg_profile_bear_2)), new o3.j(Integer.valueOf(R.drawable.bg_profile_cat_1), Integer.valueOf(R.drawable.bg_profile_cat_2)));
    private static final HashMap<String, Integer> cache = new HashMap<>();
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppIconPack.values().length];
            try {
                iArr[AppIconPack.GLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppIconPack.CREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppIconPack.NEON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppIconPack.MONO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppIconPack.BEAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VisualAssets() {
    }

    public final int appIcon(AppIconPack appIconPack) {
        l.f(appIconPack, "pack");
        int i5 = WhenMappings.$EnumSwitchMapping$0[appIconPack.ordinal()];
        if (i5 == 1) {
            return R.mipmap.ic_launcher_glass;
        }
        if (i5 == 2) {
            return R.mipmap.ic_launcher_cream;
        }
        if (i5 == 3) {
            return R.mipmap.ic_launcher_neon;
        }
        if (i5 == 4) {
            return R.mipmap.ic_launcher_mono;
        }
        if (i5 == 5) {
            return R.mipmap.ic_launcher_bear;
        }
        throw new RuntimeException();
    }

    public final int background(int i5) {
        int[] iArr = allBanners;
        return (i5 < 0 || i5 >= iArr.length) ? iArr[0] : iArr[i5];
    }

    public final int[] getAllBanners() {
        return allBanners;
    }

    public final List<o3.j> getProfilePairs() {
        return profilePairs;
    }

    public final int icon(IconPack iconPack, IconKey iconKey) {
        l.f(iconPack, "pack");
        l.f(iconKey, "key");
        String name = iconPack.name();
        Locale locale = Locale.ROOT;
        String lowerCase = name.toLowerCase(locale);
        l.e(lowerCase, "toLowerCase(...)");
        String lowerCase2 = iconKey.name().toLowerCase(locale);
        l.e(lowerCase2, "toLowerCase(...)");
        String str = "ic_" + lowerCase + "_" + lowerCase2;
        HashMap<String, Integer> hashMap = cache;
        Integer num = hashMap.get(str);
        if (num == null) {
            Application application = ServiceLocator.f10129a;
            Application application2 = ServiceLocator.f10129a;
            if (application2 == null) {
                l.j("app");
                throw null;
            }
            int identifier = application2.getResources().getIdentifier(str, "drawable", application2.getPackageName());
            if (identifier == 0) {
                identifier = R.drawable.ic_glass_daily;
            }
            num = Integer.valueOf(identifier);
            hashMap.put(str, num);
        }
        return num.intValue();
    }

    public final IconPack iconPackForAccent(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? IconPack.GLASS : IconPack.BEAR : IconPack.NEON : IconPack.LINE : IconPack.CREAM : IconPack.GLASS;
    }

    public final o3.j profilePair(int i5) {
        List<o3.j> list = profilePairs;
        return (i5 < 0 || i5 >= list.size()) ? list.get(0) : list.get(i5);
    }

    public final int toastBadge(IconPack iconPack, boolean z4, boolean z5, boolean z6, boolean z7) {
        l.f(iconPack, "pack");
        return (z6 || iconPack == IconPack.GLASS) ? R.drawable.ic_toast_whale : (z7 || iconPack == IconPack.CREAM) ? R.drawable.ic_toast_ragdoll : (z5 || iconPack == IconPack.NEON) ? R.drawable.ic_toast_cat : (z4 || iconPack == IconPack.BEAR) ? R.drawable.ic_toast_bear : iconPack == IconPack.LINE ? R.drawable.ic_line_daily : R.drawable.ic_toast_cat;
    }
}
