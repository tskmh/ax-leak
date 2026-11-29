package ei;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.BatteryStatus;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13749a;
    public final BatteryManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f13750c = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: ei.h
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return i.b(runnable);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture<?> f13751d;

    public i(@NonNull Context context) {
        this.f13749a = context;
        this.b = (BatteryManager) context.getSystemService("batterymanager");
    }

    public static /* synthetic */ Thread b(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("BatteryStatusObserver-" + System.currentTimeMillis());
        thread.setDaemon(true);
        return thread;
    }

    public static Boolean c(Intent intent, String str) {
        if (intent == null || !intent.hasExtra(str)) {
            return null;
        }
        return Boolean.valueOf(intent.getBooleanExtra(str, false));
    }

    public static Integer e(Intent intent, String str) {
        int intExtra;
        if (intent == null || !intent.hasExtra(str) || (intExtra = intent.getIntExtra(str, EditorInfoCompat.IME_FLAG_FORCE_ASCII)) == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(intExtra);
    }

    public static BatteryStatus.b g(Integer num) {
        if (num == null) {
            return BatteryStatus.b.UNKNOWN;
        }
        for (BatteryStatus.b bVar : BatteryStatus.b.values()) {
            if (bVar.b == num.intValue()) {
                return bVar;
            }
        }
        return BatteryStatus.b.UNKNOWN;
    }

    public final Integer d(int i10) {
        BatteryManager batteryManager = this.b;
        if (batteryManager == null) {
            return null;
        }
        long longProperty = batteryManager.getLongProperty(i10);
        if (longProperty != Long.MIN_VALUE) {
            return Integer.valueOf((int) longProperty);
        }
        return null;
    }

    public final Long f(int i10) {
        BatteryManager batteryManager = this.b;
        if (batteryManager == null) {
            return null;
        }
        long longProperty = batteryManager.getLongProperty(i10);
        if (longProperty != Long.MIN_VALUE) {
            return Long.valueOf(longProperty);
        }
        return null;
    }

    public final void h() {
        Integer num;
        Intent intentRegisterReceiver = this.f13749a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return;
        }
        BatteryStatus batteryStatus = new BatteryStatus();
        batteryStatus.chargeCounter = d(1);
        Integer numD = d(2);
        batteryStatus.currentNow = numD;
        if (numD != null && Math.abs(numD.intValue()) < 42000) {
            batteryStatus.currentNow = Integer.valueOf(batteryStatus.currentNow.intValue() * 1000);
        }
        Integer numD2 = d(3);
        batteryStatus.currentAverage = numD2;
        if (numD2 != null && Math.abs(numD2.intValue()) < 42000) {
            batteryStatus.currentAverage = Integer.valueOf(batteryStatus.currentAverage.intValue() * 1000);
        }
        batteryStatus.energyCounter = f(5);
        BatteryStatus.c cVarB = BatteryStatus.c.b(e(intentRegisterReceiver, NotificationCompat.CATEGORY_STATUS));
        batteryStatus.status = Integer.valueOf(cVarB.f9685a);
        BatteryStatus.b bVarG = g(e(intentRegisterReceiver, "plugged"));
        batteryStatus.plugged = Integer.valueOf(bVarG.f9678a);
        if (bVarG == BatteryStatus.b.NOT_PLUGGED) {
            Integer num2 = batteryStatus.currentNow;
            if (num2 != null && num2.intValue() > 0) {
                batteryStatus.currentNow = Integer.valueOf(-batteryStatus.currentNow.intValue());
                Integer num3 = batteryStatus.currentAverage;
                if (num3 != null) {
                    batteryStatus.currentAverage = Integer.valueOf(-num3.intValue());
                }
            }
        } else if (bVarG != BatteryStatus.b.UNKNOWN && (num = batteryStatus.currentNow) != null && num.intValue() < 0) {
            batteryStatus.currentNow = Integer.valueOf(-batteryStatus.currentNow.intValue());
            Integer num4 = batteryStatus.currentAverage;
            if (num4 != null) {
                batteryStatus.currentAverage = Integer.valueOf(-num4.intValue());
            }
        }
        Integer numE = e(intentRegisterReceiver, "level");
        Integer numE2 = e(intentRegisterReceiver, "scale");
        if (numE != null && numE2 != null) {
            batteryStatus.batteryPercentage = Integer.valueOf((numE.intValue() * 100) / numE2.intValue());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            batteryStatus.batteryLow = c(intentRegisterReceiver, "battery_low");
        }
        batteryStatus.voltage = e(intentRegisterReceiver, "voltage");
        Integer numE3 = e(intentRegisterReceiver, "temperature");
        if (numE3 != null) {
            batteryStatus.temperature = Float.valueOf(numE3.intValue() / 10.0f);
        }
        batteryStatus.technology = intentRegisterReceiver.getStringExtra("technology");
        batteryStatus.health = Integer.valueOf(BatteryStatus.a.b(e(intentRegisterReceiver, "health")));
        batteryStatus.present = c(intentRegisterReceiver, "present");
        Integer num5 = batteryStatus.currentNow;
        if (num5 != null && batteryStatus.voltage != null) {
            batteryStatus.power = Integer.valueOf((int) ((num5.intValue() / 1000.0f) * (batteryStatus.voltage.intValue() / 1000.0f)));
        }
        batteryStatus.batterySaverMode = Boolean.valueOf(((PowerManager) this.f13749a.getSystemService("power")).isPowerSaveMode());
        ok.q.h("rbx.perfdata", "perfdata battery " + bVarG.name() + " " + cVarB.name() + " " + batteryStatus.currentNow + "uAmps " + batteryStatus.power + "mW");
        NativeGLInterface.reportBatteryStatus(batteryStatus);
    }

    public void i() {
        j();
        ok.q.h("BatteryStatusObserver", "startObserving");
        this.f13751d = this.f13750c.scheduleWithFixedDelay(new Runnable() { // from class: ei.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f13746a.h();
            }
        }, 0L, 15000L, TimeUnit.MILLISECONDS);
    }

    public void j() {
        ScheduledFuture<?> scheduledFuture = this.f13751d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f13751d = null;
        }
    }
}
