package ok;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import bh.r0;
import bh.u0;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class i {
    public static void a(Context context, String str) {
        if (context == null) {
            return;
        }
        u0.x(BuildConfig.FLAVOR, str);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(str));
        if (t.a(context, intent)) {
            context.startActivity(intent);
        } else {
            Toast.makeText(context, r0.T, 0).show();
        }
    }

    public static void b(Context context) {
        a(context, "mailto:info@roblox.com");
    }
}
