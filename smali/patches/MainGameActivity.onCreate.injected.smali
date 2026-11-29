    }

    @Override // com.google.androidgamesdk.GameActivity
    public void onCreate(@org.jetbrains.annotations.Nullable android.os.Bundle r11) {
            r10 = this;
            com.axjava.Main.Start(r10)
            java.lang.String r0 = "MainGameActivity"
            java.lang.String r1 = "onCreate"
            ok.q.h(r0, r1)
            boolean r2 = com.roblox.client.startup.MainGameActivity.e0
            r3 = 2
            r4 = 0
            r6 = 0
            if (r2 == 0) goto L17
            java.lang.String r2 = "process_reuse"
            com.roblox.universalapp.logging.LoggingProtocol.i(r2, r4, r3, r6)
        L17:
            xm.a.c(r10)
            xm.a r2 = xm.a.j()
            xm.a$a r7 = xm.a.EnumC0252a.c
            r2.a(r7, r11)
