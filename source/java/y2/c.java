package y2;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c {

    public interface a {
        void onTouchExplorationStateChanged(boolean z10);
    }

    public static final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f37234a;

        public b(a aVar) {
            this.f37234a = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f37234a.equals(((b) obj).f37234a);
            }
            return false;
        }

        public int hashCode() {
            return this.f37234a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z10) {
            this.f37234a.onTouchExplorationStateChanged(z10);
        }
    }

    @Deprecated
    public static boolean a(AccessibilityManager accessibilityManager, a aVar) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new b(aVar));
    }

    @Deprecated
    public static boolean b(AccessibilityManager accessibilityManager, a aVar) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new b(aVar));
    }
}
