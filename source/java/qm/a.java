package qm;

import android.util.Log;
import com.roblox.universalapp.experience.JNIExperienceProtocol;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MessageBus f30066a;
    public Connection b;

    /* JADX INFO: renamed from: qm.a$a, reason: collision with other inner class name */
    public class C0592a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f30067a;

        public C0592a(b bVar) {
            this.f30067a = bVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            this.f30067a.a(jSONObject);
        }
    }

    public interface b {
        void a(JSONObject jSONObject);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30068a = new a();
    }

    public static a a() {
        return c.f30068a;
    }

    public void b(b bVar) {
        if (this.b != null) {
            Log.w("ExperienceProtocol", "Attempted to set ExperienceProtocol java callback, but one is already set.");
        } else {
            this.b = this.f30066a.subscribe(JNIExperienceProtocol.getLaunchId(), new C0592a(bVar));
        }
    }

    public void c() {
        Connection connection = this.b;
        if (connection == null) {
            Log.w("ExperienceProtocol", "Attempted to disconnect ExperienceProtocol java callback, but one is not connected.");
        } else {
            connection.disconnect();
            this.b = null;
        }
    }

    public a() {
        this.f30066a = MessageBus.getInstance();
        this.b = null;
    }
}
