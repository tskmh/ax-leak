package com.roblox.protocols.designfoundationsplatforminterface.generated;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Keep
public final class RGBA {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final double f9749a;
    final double b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final double f9750g;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final double f9751r;

    public RGBA(double d10, double d11, double d12, double d13) {
        this.f9751r = d10;
        this.f9750g = d11;
        this.b = d12;
        this.f9749a = d13;
    }

    public double getA() {
        return this.f9749a;
    }

    public double getB() {
        return this.b;
    }

    public double getG() {
        return this.f9750g;
    }

    public double getR() {
        return this.f9751r;
    }

    public String toString() {
        return "RGBA{r=" + this.f9751r + ",g=" + this.f9750g + ",b=" + this.b + ",a=" + this.f9749a + "}";
    }
}
