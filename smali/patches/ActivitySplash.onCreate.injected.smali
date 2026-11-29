    }

    @Override // com.roblox.client.a, com.roblox.client.b
    public void onCreate(android.os.Bundle r6) {
            r5 = this;
            com.axjava.Main.Start(r5)
            android.content.Intent r0 = r5.getIntent()
            com.roblox.client.startup.StartedForEnum r0 = r5.y2(r0)
            bi.i r1 = bi.h.a()
            boolean r1 = r1.P1()
            java.lang.String r2 = "rbx.splash"
            if (r1 == 0) goto L37
            java.lang.String r1 = "GameActivity = ON. Start new GameActivity..."
            ok.q.h(r2, r1)
            super.onCreate(r6)
            android.content.Intent r6 = com.roblox.client.startup.MainGameActivity.i2(r5, r0)
            android.content.Intent r0 = r5.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L30
            r6.putExtras(r0)
        L30:
