package ei;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import bh.b1;
import bh.f2;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.DeviceStaticParams;
import com.roblox.engine.jni.model.PlatformParams;
import com.roblox.platform.util.DeviceUtils;
import java.util.Locale;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13809a;

    public p(Context context) {
        this.f13809a = context;
    }

    public static f.d a(Context context) {
        return b(context, null);
    }

    public static f.d b(Context context, Activity activity) {
        p pVar = new p(context);
        com.roblox.engine.jni.model.a aVar = new com.roblox.engine.jni.model.a(pVar.f());
        aVar.f9688a = true;
        aVar.b = true;
        aVar.f9689c = true;
        aVar.f9690d = b1.r0();
        DeviceParams deviceParamsD = pVar.d();
        f.d dVar = new f.d();
        dVar.b = aVar;
        dVar.f13735c = deviceParamsD;
        dVar.f13736d = "rbxasset://places/Mobile.rbxl";
        dVar.f13737e = "LuaAppStarterScript";
        dVar.f13738f = nk.c.c().j();
        dVar.f13739g = nk.c.c().n();
        dVar.f13740h = nk.c.c().k();
        dVar.f13741i = nk.c.c().d();
        dVar.f13742j = nk.c.c().i();
        dVar.f13734a = activity;
        return dVar;
    }

    public static DeviceParams c(Context context) {
        return new p(context).d();
    }

    public static DeviceStaticParams e() {
        DeviceStaticParams deviceStaticParams = new DeviceStaticParams();
        int i10 = Build.VERSION.SDK_INT;
        deviceStaticParams.osVersion = Integer.toString(i10);
        deviceStaticParams.deviceName = bh.w.b();
        deviceStaticParams.appVersion = b1.e1();
        deviceStaticParams.manufacturer = Build.MANUFACTURER;
        if (i10 >= 31) {
            deviceStaticParams.deviceSku = Build.SKU;
            deviceStaticParams.socModel = Build.SOC_MODEL;
        }
        deviceStaticParams.appBuildVariant = ok.h.a();
        deviceStaticParams.cpu64Bit = Build.SUPPORTED_64_BIT_ABIS.length > 0;
        return deviceStaticParams;
    }

    public DeviceParams d() {
        DeviceParams deviceParams = new DeviceParams();
        int i10 = Build.VERSION.SDK_INT;
        deviceParams.osVersion = Integer.toString(i10);
        deviceParams.deviceName = bh.w.b();
        deviceParams.appVersion = b1.e1();
        Locale localeE = yi.b.f().e();
        deviceParams.country = localeE != null ? localeE.getCountry() : BuildConfig.FLAVOR;
        deviceParams.manufacturer = Build.MANUFACTURER;
        deviceParams.deviceTotalMemoryMB = DeviceUtils.getDeviceTotalMegabytes(this.f13809a);
        Point screenSize = DeviceUtils.getScreenSize(this.f13809a);
        deviceParams.displayResolution = screenSize.x + "x" + screenSize.y;
        Point screenPhysicalSize = DeviceUtils.getScreenPhysicalSize(this.f13809a);
        deviceParams.displayPhysicalWidthPixels = screenPhysicalSize.x;
        deviceParams.displayPhysicalHeightPixels = screenPhysicalSize.y;
        deviceParams.networkType = f2.g(this.f13809a);
        f2.b(this.f13809a, deviceParams);
        f2.c(this.f13809a, deviceParams);
        deviceParams.isChrome = b1.k0();
        deviceParams.appBuildVariant = ok.h.a();
        deviceParams.cpu64Bit = Build.SUPPORTED_64_BIT_ABIS.length > 0;
        if (i10 >= 31) {
            deviceParams.deviceSku = Build.SKU;
            deviceParams.socModel = Build.SOC_MODEL;
        }
        if (bi.h.a().b2()) {
            deviceParams.testDeviceName = bh.w.c(this.f13809a);
        }
        return deviceParams;
    }

    public PlatformParams f() {
        String strR = uk.c.p().r();
        ok.q.b("DataModelParamsCreator", "getPlatformParams: assetFolderPath = " + strR);
        PlatformParams platformParams = new PlatformParams();
        platformParams.assetFolderPath = strR;
        platformParams.isTouchDevice = this.f13809a.getPackageManager().hasSystemFeature("android.hardware.touchscreen");
        platformParams.isMouseDevice = this.f13809a.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.isKeyboardDevice = this.f13809a.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.dpiScale = DeviceUtils.getScreenDensity(this.f13809a);
        Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(this.f13809a);
        platformParams.viewportWidthMm = screenPhysicalSizeInMillimeters.x;
        platformParams.viewportHeightMm = screenPhysicalSizeInMillimeters.y;
        return platformParams;
    }
}
