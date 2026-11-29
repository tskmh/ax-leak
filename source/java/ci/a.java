package ci;

import backtraceio.library.anr.BacktraceANRSettings;
import backtraceio.library.services.BacktraceMetrics;
import bi.i;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.client.flags.c;
import com.roblox.platform.http.interfaces.ThumbnailsInterface;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a extends c implements i {
    public final com.roblox.client.flags.a.b A;
    public final com.roblox.client.flags.a.i A0;
    public final com.roblox.client.flags.a.C0145a A1;
    public final com.roblox.client.flags.a.d A2;
    public final com.roblox.client.flags.a.f A3;
    public final com.roblox.client.flags.a.d A4;
    public final com.roblox.client.flags.a.d A5;
    public final com.roblox.client.flags.a.d A6;
    public final com.roblox.client.flags.a.b B;
    public final com.roblox.client.flags.a.C0145a B0;
    public final com.roblox.client.flags.a.C0145a B1;
    public final com.roblox.client.flags.a.f B2;
    public final com.roblox.client.flags.a.d B3;
    public final com.roblox.client.flags.a.d B4;
    public final com.roblox.client.flags.a.d B5;
    public final com.roblox.client.flags.a.d B6;
    public final com.roblox.client.flags.a.b C;
    public final com.roblox.client.flags.a.C0145a C0;
    public final com.roblox.client.flags.a.C0145a C1;
    public final com.roblox.client.flags.a.d C2;
    public final com.roblox.client.flags.a.f C3;
    public final com.roblox.client.flags.a.d C4;
    public final com.roblox.client.flags.a.d C5;
    public final com.roblox.client.flags.a.d C6;
    public final com.roblox.client.flags.a.C0145a D;
    public final com.roblox.client.flags.a.C0145a D0;
    public final com.roblox.client.flags.a.C0145a D1;
    public final com.roblox.client.flags.a.d D2;
    public final com.roblox.client.flags.a.d D3;
    public final com.roblox.client.flags.a.d D4;
    public final com.roblox.client.flags.a.d D5;
    public final com.roblox.client.flags.a.d D6;
    public final com.roblox.client.flags.a.C0145a E;
    public final com.roblox.client.flags.a.C0145a E0;
    public final com.roblox.client.flags.a.C0145a E1;
    public final com.roblox.client.flags.a.d E2;
    public final com.roblox.client.flags.a.d E3;
    public final com.roblox.client.flags.a.f E4;
    public final com.roblox.client.flags.a.d E5;
    public final com.roblox.client.flags.a.d E6;
    public final com.roblox.client.flags.a.c F;
    public final com.roblox.client.flags.a.C0145a F0;
    public final com.roblox.client.flags.a.C0145a F1;
    public final com.roblox.client.flags.a.d F2;
    public final com.roblox.client.flags.a.d F3;
    public final com.roblox.client.flags.a.f F4;
    public final com.roblox.client.flags.a.d F5;
    public final com.roblox.client.flags.a.f F6;
    public final com.roblox.client.flags.a.C0145a G;
    public final com.roblox.client.flags.a.C0145a G0;
    public final com.roblox.client.flags.a.C0145a G1;
    public final com.roblox.client.flags.a.d G2;
    public final com.roblox.client.flags.a.f G3;
    public final com.roblox.client.flags.a.d G4;
    public final com.roblox.client.flags.a.d G5;
    public final com.roblox.client.flags.a.d G6;
    public final com.roblox.client.flags.a.C0145a H;
    public final com.roblox.client.flags.a.C0145a H0;
    public final com.roblox.client.flags.a.b H1;
    public final com.roblox.client.flags.a.d H2;
    public final com.roblox.client.flags.a.f H3;
    public final com.roblox.client.flags.a.d H4;
    public final com.roblox.client.flags.a.d H5;
    public final com.roblox.client.flags.a.d H6;
    public final com.roblox.client.flags.a.i I;
    public final com.roblox.client.flags.a.C0145a I0;
    public final com.roblox.client.flags.a.C0145a I1;
    public final com.roblox.client.flags.a.d I2;
    public final com.roblox.client.flags.a.f I3;
    public final com.roblox.client.flags.a.d I4;
    public final com.roblox.client.flags.a.d I5;
    public final com.roblox.client.flags.a.d I6;
    public final com.roblox.client.flags.a.C0145a J;
    public final com.roblox.client.flags.a.C0145a J0;
    public final com.roblox.client.flags.a.i J1;
    public final com.roblox.client.flags.a.d J2;
    public final com.roblox.client.flags.a.f J3;
    public final com.roblox.client.flags.a.d J4;
    public final com.roblox.client.flags.a.d J5;
    public final com.roblox.client.flags.a.d J6;
    public final com.roblox.client.flags.a.C0145a K;
    public final com.roblox.client.flags.a.C0145a K0;
    public final com.roblox.client.flags.a.b K1;
    public final com.roblox.client.flags.a.d K2;
    public final com.roblox.client.flags.a.g K3;
    public final com.roblox.client.flags.a.d K4;
    public final com.roblox.client.flags.a.d K5;
    public final com.roblox.client.flags.a.d K6;
    public final com.roblox.client.flags.a.i L;
    public final com.roblox.client.flags.a.C0145a L0;
    public final com.roblox.client.flags.a.b L1;
    public final com.roblox.client.flags.a.d L2;
    public final com.roblox.client.flags.a.d L3;
    public final com.roblox.client.flags.a.d L4;
    public final com.roblox.client.flags.a.d L5;
    public final com.roblox.client.flags.a.d L6;
    public final com.roblox.client.flags.a.i M;
    public final com.roblox.client.flags.a.C0145a M0;
    public final com.roblox.client.flags.a.b M1;
    public final com.roblox.client.flags.a.d M2;
    public final com.roblox.client.flags.a.d M3;
    public final com.roblox.client.flags.a.d M4;
    public final com.roblox.client.flags.a.d M5;
    public final com.roblox.client.flags.a.d M6;
    public final com.roblox.client.flags.a.i N;
    public final com.roblox.client.flags.a.C0145a N0;
    public final com.roblox.client.flags.a.b N1;
    public final com.roblox.client.flags.a.d N2;
    public final com.roblox.client.flags.a.d N3;
    public final com.roblox.client.flags.a.d N4;
    public final com.roblox.client.flags.a.d N5;
    public final com.roblox.client.flags.a.d N6;
    public final com.roblox.client.flags.a.i O;
    public final com.roblox.client.flags.a.C0145a O0;
    public final com.roblox.client.flags.a.C0145a O1;
    public final com.roblox.client.flags.a.d O2;
    public final com.roblox.client.flags.a.d O3;
    public final com.roblox.client.flags.a.d O4;
    public final com.roblox.client.flags.a.d O5;
    public final com.roblox.client.flags.a.d O6;
    public final com.roblox.client.flags.a.b P;
    public final com.roblox.client.flags.a.C0145a P0;
    public final com.roblox.client.flags.a.C0145a P1;
    public final com.roblox.client.flags.a.d P2;
    public final com.roblox.client.flags.a.d P3;
    public final com.roblox.client.flags.a.d P4;
    public final com.roblox.client.flags.a.d P5;
    public final com.roblox.client.flags.a.d P6;
    public final com.roblox.client.flags.a.c Q;
    public final com.roblox.client.flags.a.C0145a Q0;
    public final com.roblox.client.flags.a.C0145a Q1;
    public final com.roblox.client.flags.a.d Q2;
    public final com.roblox.client.flags.a.d Q3;
    public final com.roblox.client.flags.a.d Q4;
    public final com.roblox.client.flags.a.d Q5;
    public final com.roblox.client.flags.a.b R;
    public final com.roblox.client.flags.a.C0145a R0;
    public final com.roblox.client.flags.a.C0145a R1;
    public final com.roblox.client.flags.a.d R2;
    public final com.roblox.client.flags.a.d R3;
    public final com.roblox.client.flags.a.d R4;
    public final com.roblox.client.flags.a.d R5;
    public final com.roblox.client.flags.a.b S;
    public final com.roblox.client.flags.a.C0145a S0;
    public final com.roblox.client.flags.a.C0145a S1;
    public final com.roblox.client.flags.a.d S2;
    public final com.roblox.client.flags.a.d S3;
    public final com.roblox.client.flags.a.d S4;
    public final com.roblox.client.flags.a.d S5;
    public final com.roblox.client.flags.a.C0145a T;
    public final com.roblox.client.flags.a.C0145a T0;
    public final com.roblox.client.flags.a.c T1;
    public final com.roblox.client.flags.a.d T2;
    public final com.roblox.client.flags.a.d T3;
    public final com.roblox.client.flags.a.d T4;
    public final com.roblox.client.flags.a.d T5;
    public final com.roblox.client.flags.a.c U;
    public final com.roblox.client.flags.a.b U0;
    public final com.roblox.client.flags.a.c U1;
    public final com.roblox.client.flags.a.d U2;
    public final com.roblox.client.flags.a.d U3;
    public final com.roblox.client.flags.a.d U4;
    public final com.roblox.client.flags.a.d U5;
    public final com.roblox.client.flags.a.i V;
    public final com.roblox.client.flags.a.c V0;
    public final com.roblox.client.flags.a.c V1;
    public final com.roblox.client.flags.a.d V2;
    public final com.roblox.client.flags.a.d V3;
    public final com.roblox.client.flags.a.d V4;
    public final com.roblox.client.flags.a.d V5;
    public final com.roblox.client.flags.a.i W;
    public final com.roblox.client.flags.a.C0145a W0;
    public final com.roblox.client.flags.a.b W1;
    public final com.roblox.client.flags.a.d W2;
    public final com.roblox.client.flags.a.d W3;
    public final com.roblox.client.flags.a.d W4;
    public final com.roblox.client.flags.a.g W5;
    public final com.roblox.client.flags.a.i X;
    public final com.roblox.client.flags.a.b X0;
    public final com.roblox.client.flags.a.C0145a X1;
    public final com.roblox.client.flags.a.d X2;
    public final com.roblox.client.flags.a.d X3;
    public final com.roblox.client.flags.a.d X4;
    public final com.roblox.client.flags.a.g X5;
    public final com.roblox.client.flags.a.C0145a Y;
    public final com.roblox.client.flags.a.C0145a Y0;
    public final com.roblox.client.flags.a.C0145a Y1;
    public final com.roblox.client.flags.a.d Y2;
    public final com.roblox.client.flags.a.d Y3;
    public final com.roblox.client.flags.a.d Y4;
    public final com.roblox.client.flags.a.f Y5;
    public final com.roblox.client.flags.a.i Z;
    public final com.roblox.client.flags.a.C0145a Z0;
    public final com.roblox.client.flags.a.C0145a Z1;
    public final com.roblox.client.flags.a.f Z2;
    public final com.roblox.client.flags.a.d Z3;
    public final com.roblox.client.flags.a.d Z4;
    public final com.roblox.client.flags.a.f Z5;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5269a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5270a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5271a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5272a3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5273a4;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5274a5;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5275a6;
    public final com.roblox.client.flags.a.b b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5276b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5277b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5278b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5279b3;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5280b4;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5281b5;

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5282b6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5283c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5284c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5285c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5286c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5287c3;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5288c4;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5289c5;

    /* JADX INFO: renamed from: c6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5290c6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5291d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5292d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5293d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5294d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5295d3;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5296d4;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5297d5;

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5298d6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5299e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5300e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5301e1;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5302e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5303e3;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5304e4;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5305e5;

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5306e6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5307f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5308f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5309f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5310f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5311f3;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5312f4;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5313f5;

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5314f6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5315g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5316g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5317g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5318g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5319g3;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5320g4;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5321g5;

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5322g6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5323h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5324h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5325h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5326h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5327h3;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5328h4;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5329h5;

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5330h6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5331i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5332i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5333i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5334i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5335i3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5336i4;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5337i5;

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5338i6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5339j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.roblox.client.flags.a.c f5340j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5341j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5342j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5343j3;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5344j4;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5345j5;

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5346j6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5347k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5348k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5349k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5350k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5351k3;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5352k4;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5353k5;

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5354k6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5355l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5356l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5357l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5358l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5359l3;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5360l4;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5361l5;

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5362l6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5363m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5364m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5365m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public final com.roblox.client.flags.a.c f5366m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5367m3;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5368m4;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5369m5;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5370m6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5371n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5372n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5373n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5374n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5375n3;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5376n4;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5377n5;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5378n6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5379o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5380o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5381o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5382o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5383o3;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5384o4;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5385o5;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5386o6;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5387p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5388p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5389p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5390p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5391p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5392p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5393p5;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5394p6;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.roblox.client.flags.a.c f5395q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5396q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5397q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5398q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5399q3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5400q4;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5401q5;

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5402q6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5403r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5404r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5405r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5406r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5407r3;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5408r4;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5409r5;

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5410r6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5411s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5412s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5413s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5414s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5415s3;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5416s4;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5417s5;

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5418s6;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5419t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5420t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5421t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5422t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5423t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5424t4;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5425t5;

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5426t6;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5427u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5428u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5429u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5430u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5431u3;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5432u4;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5433u5;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5434u6;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5435v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5436v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5437v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5438v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5439v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5440v4;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5441v5;

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5442v6;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5443w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5444w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5445w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public final com.roblox.client.flags.a.g f5446w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5447w3;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5448w4;
    public final com.roblox.client.flags.a.d w5;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5449w6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.roblox.client.flags.a.b f5450x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5451x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5452x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5453x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5454x3;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public final com.roblox.client.flags.a.f f5455x4;
    public final com.roblox.client.flags.a.d x5;

    /* JADX INFO: renamed from: x6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5456x6;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5457y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5458y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5459y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5460y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5461y3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5462y4;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5463y5;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5464y6;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final com.roblox.client.flags.a.i f5465z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5466z0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public final com.roblox.client.flags.a.C0145a f5467z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5468z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5469z3;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5470z4;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5471z5;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    public final com.roblox.client.flags.a.d f5472z6;

    public a() {
        com.roblox.client.flags.a.b bVar = new com.roblox.client.flags.a.b("InfluxThrottleRate", 10, false);
        this.b = bVar;
        f6("InfluxThrottleRate", bVar);
        com.roblox.client.flags.a.i iVar = new com.roblox.client.flags.a.i("InfluxTcpHost", "ec2-54-165-151-168.compute-1.amazonaws.com", false);
        this.f5283c = iVar;
        f6("InfluxTcpHost", iVar);
        com.roblox.client.flags.a.b bVar2 = new com.roblox.client.flags.a.b("InfluxTcpPort", 8094, false);
        this.f5291d = bVar2;
        f6("InfluxTcpPort", bVar2);
        com.roblox.client.flags.a.b bVar3 = new com.roblox.client.flags.a.b("InfluxTcpTimeToLiveInSeconds", 10, false);
        this.f5299e = bVar3;
        f6("InfluxTcpTimeToLiveInSeconds", bVar3);
        com.roblox.client.flags.a.i iVar2 = new com.roblox.client.flags.a.i("NotificationStreamPath", "notificationstream/embedded", false);
        this.f5307f = iVar2;
        f6("NotificationStreamPath", iVar2);
        com.roblox.client.flags.a.b bVar4 = new com.roblox.client.flags.a.b("NumberOfFailedLoginsBeforeResetPasswordMessage", 5, false);
        this.f5315g = bVar4;
        f6("NumberOfFailedLoginsBeforeResetPasswordMessage", bVar4);
        Boolean bool = Boolean.FALSE;
        com.roblox.client.flags.a.C0145a c0145a = new com.roblox.client.flags.a.C0145a("FFlagAppRatingTelemetry", bool, false);
        this.f5323h = c0145a;
        f6("FFlagAppRatingTelemetry", c0145a);
        com.roblox.client.flags.a.C0145a c0145a2 = new com.roblox.client.flags.a.C0145a("AndroidTextFieldDefaultHintFix", bool, false);
        this.f5331i = c0145a2;
        f6("AndroidTextFieldDefaultHintFix", c0145a2);
        com.roblox.client.flags.a.b bVar5 = new com.roblox.client.flags.a.b("AppRatingsPlayTimeInMinutes", 10, false);
        this.f5339j = bVar5;
        f6("AppRatingsPlayTimeInMinutes", bVar5);
        com.roblox.client.flags.a.b bVar6 = new com.roblox.client.flags.a.b("AppRatingsNumberOfFriendsForLaunch", 1, false);
        this.f5347k = bVar6;
        f6("AppRatingsNumberOfFriendsForLaunch", bVar6);
        com.roblox.client.flags.a.b bVar7 = new com.roblox.client.flags.a.b("AppRatingsLaunchCount", 3, false);
        this.f5355l = bVar7;
        f6("AppRatingsLaunchCount", bVar7);
        com.roblox.client.flags.a.b bVar8 = new com.roblox.client.flags.a.b("AppRatingsDaysSinceFirstUse", 5, false);
        this.f5363m = bVar8;
        f6("AppRatingsDaysSinceFirstUse", bVar8);
        com.roblox.client.flags.a.b bVar9 = new com.roblox.client.flags.a.b("AppRatingsLaunchesUntilReminder", 4, false);
        this.f5371n = bVar9;
        f6("AppRatingsLaunchesUntilReminder", bVar9);
        com.roblox.client.flags.a.b bVar10 = new com.roblox.client.flags.a.b("AppRatingsDaysUntilReminder", 6, false);
        this.f5379o = bVar10;
        f6("AppRatingsDaysUntilReminder", bVar10);
        com.roblox.client.flags.a.b bVar11 = new com.roblox.client.flags.a.b("AppRatingsGamesPlayed", 7, false);
        this.f5387p = bVar11;
        f6("AppRatingsGamesPlayed", bVar11);
        com.roblox.client.flags.a.c cVar = new com.roblox.client.flags.a.c("TimeBeforeWebViewRefreshInMs", 180000L, false);
        this.f5395q = cVar;
        f6("TimeBeforeWebViewRefreshInMs", cVar);
        com.roblox.client.flags.a.b bVar12 = new com.roblox.client.flags.a.b("EventStreamBatchSize", 10, false);
        this.f5403r = bVar12;
        f6("EventStreamBatchSize", bVar12);
        com.roblox.client.flags.a.b bVar13 = new com.roblox.client.flags.a.b("EventStreamBatchTimeInSecs", 60, false);
        this.f5411s = bVar13;
        f6("EventStreamBatchTimeInSecs", bVar13);
        com.roblox.client.flags.a.b bVar14 = new com.roblox.client.flags.a.b("MinFunCaptchaWidthInPx", 400, false);
        this.f5419t = bVar14;
        f6("MinFunCaptchaWidthInPx", bVar14);
        com.roblox.client.flags.a.b bVar15 = new com.roblox.client.flags.a.b("MinFunCaptchaHeightInPx", 500, false);
        this.f5427u = bVar15;
        f6("MinFunCaptchaHeightInPx", bVar15);
        com.roblox.client.flags.a.i iVar3 = new com.roblox.client.flags.a.i("CrashpadUploadToBacktraceUrl", "https://uploads.backtrace.rbx.com/post", false);
        this.f5435v = iVar3;
        f6("CrashpadUploadToBacktraceUrl", iVar3);
        com.roblox.client.flags.a.i iVar4 = new com.roblox.client.flags.a.i("CrashpadUploadToBacktraceAndroidPlayerToken", "3fd27180e359d21ab86e48526adecaf75bfb062c138eb23e847ef1ed906f9aaf", false);
        this.f5443w = iVar4;
        f6("CrashpadUploadToBacktraceAndroidPlayerToken", iVar4);
        com.roblox.client.flags.a.b bVar16 = new com.roblox.client.flags.a.b("JavaCrashUploadToBacktracePercentage", 10, false);
        this.f5450x = bVar16;
        f6("JavaCrashUploadToBacktracePercentage", bVar16);
        com.roblox.client.flags.a.i iVar5 = new com.roblox.client.flags.a.i("JavaCrashUploadToBacktraceUrl", "https://uploads.backtrace.rbx.com/post", false);
        this.f5457y = iVar5;
        f6("JavaCrashUploadToBacktraceUrl", iVar5);
        com.roblox.client.flags.a.i iVar6 = new com.roblox.client.flags.a.i("JavaCrashUploadToBacktraceToken", "1d680abdb860308199d85e6e5b570e6990f0693c3f3a3628905f9157318fa0ea", false);
        this.f5465z = iVar6;
        f6("JavaCrashUploadToBacktraceToken", iVar6);
        com.roblox.client.flags.a.b bVar17 = new com.roblox.client.flags.a.b("JavaANRUploadToBacktracePercentage", 10, false);
        this.A = bVar17;
        f6("JavaANRUploadToBacktracePercentage", bVar17);
        Integer numValueOf = Integer.valueOf(BacktraceANRSettings.DEFAULT_ANR_TIMEOUT);
        com.roblox.client.flags.a.b bVar18 = new com.roblox.client.flags.a.b("JavaANRMaximumTimeout", numValueOf, false);
        this.B = bVar18;
        f6("JavaANRMaximumTimeout", bVar18);
        com.roblox.client.flags.a.b bVar19 = new com.roblox.client.flags.a.b("DefaultTapFilterLevel", 0, false);
        this.C = bVar19;
        f6("DefaultTapFilterLevel", bVar19);
        Boolean bool2 = Boolean.TRUE;
        com.roblox.client.flags.a.C0145a c0145a3 = new com.roblox.client.flags.a.C0145a("EnableTencentLinkingFeature", bool2, false);
        this.D = c0145a3;
        f6("EnableTencentLinkingFeature", c0145a3);
        com.roblox.client.flags.a.C0145a c0145a4 = new com.roblox.client.flags.a.C0145a("DisableLoadingOfRobuxUrlForTencentBuild", bool2, false);
        this.E = c0145a4;
        f6("DisableLoadingOfRobuxUrlForTencentBuild", c0145a4);
        com.roblox.client.flags.a.c cVar2 = new com.roblox.client.flags.a.c("EnableGameOrientationWithDelayInMs", 0L, false);
        this.F = cVar2;
        f6("EnableGameOrientationWithDelayInMs", cVar2);
        com.roblox.client.flags.a.C0145a c0145a5 = new com.roblox.client.flags.a.C0145a("EnableTencentWebHelpPage", bool, false);
        this.G = c0145a5;
        f6("EnableTencentWebHelpPage", c0145a5);
        com.roblox.client.flags.a.C0145a c0145a6 = new com.roblox.client.flags.a.C0145a("EnableTencentMSDKNotice", bool, false);
        this.H = c0145a6;
        f6("EnableTencentMSDKNotice", c0145a6);
        com.roblox.client.flags.a.i iVar7 = new com.roblox.client.flags.a.i("TencentMSDKNoticeActivityPath", "/act", false);
        this.I = iVar7;
        f6("TencentMSDKNoticeActivityPath", iVar7);
        com.roblox.client.flags.a.C0145a c0145a7 = new com.roblox.client.flags.a.C0145a("EnableFetchAgreementRetryOnLogin", bool, false);
        this.J = c0145a7;
        f6("EnableFetchAgreementRetryOnLogin", c0145a7);
        com.roblox.client.flags.a.C0145a c0145a8 = new com.roblox.client.flags.a.C0145a("EnableAgreementIdReuseOnSignUp", bool, false);
        this.K = c0145a8;
        f6("EnableAgreementIdReuseOnSignUp", c0145a8);
        com.roblox.client.flags.a.i iVar8 = new com.roblox.client.flags.a.i("DefaultLuobuShareThumbnailsSize", ThumbnailsInterface.HEADSHOT_SIZE_150X150, false);
        this.L = iVar8;
        f6("DefaultLuobuShareThumbnailsSize", iVar8);
        com.roblox.client.flags.a.i iVar9 = new com.roblox.client.flags.a.i("DefaultLuobuShareThumbnailsFormat", ThumbnailsInterface.FORMAT_PNG, false);
        this.M = iVar9;
        f6("DefaultLuobuShareThumbnailsFormat", iVar9);
        com.roblox.client.flags.a.i iVar10 = new com.roblox.client.flags.a.i("DefaultLuobuHelpCenterThumbnailsSize", "75x75", false);
        this.N = iVar10;
        f6("DefaultLuobuHelpCenterThumbnailsSize", iVar10);
        com.roblox.client.flags.a.i iVar11 = new com.roblox.client.flags.a.i("DefaultLuobuHelpCenterThumbnailsFormat", "png", false);
        this.O = iVar11;
        f6("DefaultLuobuHelpCenterThumbnailsFormat", iVar11);
        com.roblox.client.flags.a.b bVar20 = new com.roblox.client.flags.a.b("LuobuShareThumbnailsRetryNumber", 3, false);
        this.P = bVar20;
        f6("LuobuShareThumbnailsRetryNumber", bVar20);
        com.roblox.client.flags.a.c cVar3 = new com.roblox.client.flags.a.c("RetryIntervalMs", 500L, false);
        this.Q = cVar3;
        f6("RetryIntervalMs", cVar3);
        com.roblox.client.flags.a.b bVar21 = new com.roblox.client.flags.a.b("LuobuThumbnailRetryBackoffMultiplier", 1, false);
        this.R = bVar21;
        f6("LuobuThumbnailRetryBackoffMultiplier", bVar21);
        com.roblox.client.flags.a.b bVar22 = new com.roblox.client.flags.a.b("LuobuShareThumbnailsRetryTimeoutMs", numValueOf, false);
        this.S = bVar22;
        f6("LuobuShareThumbnailsRetryTimeoutMs", bVar22);
        com.roblox.client.flags.a.C0145a c0145a9 = new com.roblox.client.flags.a.C0145a("TestCJVPayAPI", bool, false);
        this.T = c0145a9;
        f6("TestCJVPayAPI", c0145a9);
        com.roblox.client.flags.a.c cVar4 = new com.roblox.client.flags.a.c("NativeTextBoxOpenUpdateWaitTimeMs", 200L, false);
        this.U = cVar4;
        f6("NativeTextBoxOpenUpdateWaitTimeMs", cVar4);
        com.roblox.client.flags.a.i iVar12 = new com.roblox.client.flags.a.i("CustomLuobuCorpUrl", "https://roblox.qq.com/?webview=true0409", false);
        this.V = iVar12;
        f6("CustomLuobuCorpUrl", iVar12);
        com.roblox.client.flags.a.i iVar13 = new com.roblox.client.flags.a.i("ChannelIdsEnabledForStructureShare", BuildConfig.FLAVOR, false);
        this.W = iVar13;
        f6("ChannelIdsEnabledForStructureShare", iVar13);
        com.roblox.client.flags.a.i iVar14 = new com.roblox.client.flags.a.i("LuobuShareUrl", "https://luobu.qq.com/fx/a20210622fxy/index.html", false);
        this.X = iVar14;
        f6("LuobuShareUrl", iVar14);
        com.roblox.client.flags.a.C0145a c0145a10 = new com.roblox.client.flags.a.C0145a("EnableLuobuSignupCheck", bool, false);
        this.Y = c0145a10;
        f6("EnableLuobuSignupCheck", c0145a10);
        com.roblox.client.flags.a.i iVar15 = new com.roblox.client.flags.a.i("LuobuAgeRatingInstructionUrl", "https://roblox.qq.com/m/m202106/newsDetail.html?newsid=14640697", false);
        this.Z = iVar15;
        f6("LuobuAgeRatingInstructionUrl", iVar15);
        com.roblox.client.flags.a.C0145a c0145a11 = new com.roblox.client.flags.a.C0145a("FFlagShouldDisableAdIds", bool, false);
        this.f5269a0 = c0145a11;
        f6("FFlagShouldDisableAdIds", c0145a11);
        com.roblox.client.flags.a.C0145a c0145a12 = new com.roblox.client.flags.a.C0145a("FFlagDisableLuobuAutoLoginCheckImprovement2", bool, false);
        this.f5276b0 = c0145a12;
        f6("FFlagDisableLuobuAutoLoginCheckImprovement2", c0145a12);
        com.roblox.client.flags.a.C0145a c0145a13 = new com.roblox.client.flags.a.C0145a("FFlagDisableLuobuTDMReport", bool, false);
        this.f5284c0 = c0145a13;
        f6("FFlagDisableLuobuTDMReport", c0145a13);
        com.roblox.client.flags.a.C0145a c0145a14 = new com.roblox.client.flags.a.C0145a("EnabledLuobuSignupSuspensionNotice", bool, false);
        this.f5292d0 = c0145a14;
        f6("EnabledLuobuSignupSuspensionNotice", c0145a14);
        com.roblox.client.flags.a.i iVar16 = new com.roblox.client.flags.a.i("LuobuSignupSuspensionNoticeUrl", "https://roblox.qq.com/m/m202106/newsDetail.html?newsid=15196933", false);
        this.f5300e0 = iVar16;
        f6("LuobuSignupSuspensionNoticeUrl", iVar16);
        com.roblox.client.flags.a.i iVar17 = new com.roblox.client.flags.a.i("AndroidIAPList", BuildConfig.FLAVOR, false);
        this.f5308f0 = iVar17;
        f6("AndroidIAPList", iVar17);
        com.roblox.client.flags.a.i iVar18 = new com.roblox.client.flags.a.i("AndroidIAPSubList", BuildConfig.FLAVOR, false);
        this.f5316g0 = iVar18;
        f6("AndroidIAPSubList", iVar18);
        com.roblox.client.flags.a.C0145a c0145a15 = new com.roblox.client.flags.a.C0145a("EnableBackgroundExperiment", bool, false);
        this.f5324h0 = c0145a15;
        f6("EnableBackgroundExperiment", c0145a15);
        com.roblox.client.flags.a.C0145a c0145a16 = new com.roblox.client.flags.a.C0145a("GrantPendingPurchaseIntervalEnabled", bool, false);
        this.f5332i0 = c0145a16;
        f6("GrantPendingPurchaseIntervalEnabled", c0145a16);
        com.roblox.client.flags.a.c cVar5 = new com.roblox.client.flags.a.c("GrantPendingPurchaseInterval", 10L, false);
        this.f5340j0 = cVar5;
        f6("GrantPendingPurchaseInterval", cVar5);
        com.roblox.client.flags.a.b bVar23 = new com.roblox.client.flags.a.b("MemoryInfoThresholdsMaxAndroidVersionAllowed", 33, false);
        this.f5348k0 = bVar23;
        f6("MemoryInfoThresholdsMaxAndroidVersionAllowed", bVar23);
        com.roblox.client.flags.a.b bVar24 = new com.roblox.client.flags.a.b("AndroidApplicationExitReasonNumEntriesToFetch", 10, false);
        this.f5356l0 = bVar24;
        f6("AndroidApplicationExitReasonNumEntriesToFetch", bVar24);
        com.roblox.client.flags.a.C0145a c0145a17 = new com.roblox.client.flags.a.C0145a("EnableIrisGameJoinAndroid2", bool, false);
        this.f5364m0 = c0145a17;
        f6("EnableIrisGameJoinAndroid2", c0145a17);
        com.roblox.client.flags.a.i iVar19 = new com.roblox.client.flags.a.i("BacktraceLogSize", "200", false);
        this.f5372n0 = iVar19;
        f6("BacktraceLogSize", iVar19);
        com.roblox.client.flags.a.C0145a c0145a18 = new com.roblox.client.flags.a.C0145a("RemoveUserThemeSignalRReceiver", bool, false);
        this.f5380o0 = c0145a18;
        f6("RemoveUserThemeSignalRReceiver", c0145a18);
        com.roblox.client.flags.a.C0145a c0145a19 = new com.roblox.client.flags.a.C0145a("DisableSendrSilentPushNotificationDisplay", bool, true);
        this.f5388p0 = c0145a19;
        f6("DisableSendrSilentPushNotificationDisplay", c0145a19);
        com.roblox.client.flags.a.C0145a c0145a20 = new com.roblox.client.flags.a.C0145a("DisableUserAgeCheckInPushUpsell", bool, false);
        this.f5396q0 = c0145a20;
        f6("DisableUserAgeCheckInPushUpsell", c0145a20);
        com.roblox.client.flags.a.C0145a c0145a21 = new com.roblox.client.flags.a.C0145a("DisablePushReceivedNativeLogging", bool, true);
        this.f5404r0 = c0145a21;
        f6("DisablePushReceivedNativeLogging", c0145a21);
        com.roblox.client.flags.a.C0145a c0145a22 = new com.roblox.client.flags.a.C0145a("EnableMaquettesForceKill", bool, false);
        this.f5412s0 = c0145a22;
        f6("EnableMaquettesForceKill", c0145a22);
        com.roblox.client.flags.a.C0145a c0145a23 = new com.roblox.client.flags.a.C0145a("CleanupHttpAgentOnRestart", bool, true);
        this.f5420t0 = c0145a23;
        f6("CleanupHttpAgentOnRestart", c0145a23);
        com.roblox.client.flags.a.C0145a c0145a24 = new com.roblox.client.flags.a.C0145a("RetryFlagPrefetchOnBackgroundFailure", bool, true);
        this.f5428u0 = c0145a24;
        f6("RetryFlagPrefetchOnBackgroundFailure", c0145a24);
        com.roblox.client.flags.a.C0145a c0145a25 = new com.roblox.client.flags.a.C0145a("AndroidAddBuildVariantToGlobalTags", bool, true);
        this.f5436v0 = c0145a25;
        f6("AndroidAddBuildVariantToGlobalTags", c0145a25);
        com.roblox.client.flags.a.b bVar25 = new com.roblox.client.flags.a.b("QuestDeviceAttestationTimeoutMs", 3000, false);
        this.f5444w0 = bVar25;
        f6("QuestDeviceAttestationTimeoutMs", bVar25);
        com.roblox.client.flags.a.C0145a c0145a26 = new com.roblox.client.flags.a.C0145a("DisableLoginSignupScreenshot", bool, true);
        this.f5451x0 = c0145a26;
        f6("DisableLoginSignupScreenshot", c0145a26);
        com.roblox.client.flags.a.C0145a c0145a27 = new com.roblox.client.flags.a.C0145a("ValidateAppAssetsContentProviderCaller", bool, false);
        this.f5458y0 = c0145a27;
        f6("ValidateAppAssetsContentProviderCaller", c0145a27);
        com.roblox.client.flags.a.C0145a c0145a28 = new com.roblox.client.flags.a.C0145a("EnableUpsellRobuxBonusItemIXPExperiment", bool, false);
        this.f5466z0 = c0145a28;
        f6("EnableUpsellRobuxBonusItemIXPExperiment", c0145a28);
        com.roblox.client.flags.a.i iVar20 = new com.roblox.client.flags.a.i("UpsellRobuxBonusItemProductIdList", BuildConfig.FLAVOR, false);
        this.A0 = iVar20;
        f6("UpsellRobuxBonusItemProductIdList", iVar20);
        com.roblox.client.flags.a.C0145a c0145a29 = new com.roblox.client.flags.a.C0145a("EnableScreentimeClientBehavior", bool, false);
        this.B0 = c0145a29;
        f6("EnableScreentimeClientBehavior", c0145a29);
        com.roblox.client.flags.a.C0145a c0145a30 = new com.roblox.client.flags.a.C0145a("EnablePreferImmediatelyAvailableCredentialsSupport", bool, true);
        this.C0 = c0145a30;
        f6("EnablePreferImmediatelyAvailableCredentialsSupport", c0145a30);
        com.roblox.client.flags.a.C0145a c0145a31 = new com.roblox.client.flags.a.C0145a("EnableUsernameParameterForCMPasswords", bool, true);
        this.D0 = c0145a31;
        f6("EnableUsernameParameterForCMPasswords", c0145a31);
        com.roblox.client.flags.a.C0145a c0145a32 = new com.roblox.client.flags.a.C0145a("EnableAppsFlyerOptOutStorageAndroid", bool, true);
        this.E0 = c0145a32;
        f6("EnableAppsFlyerOptOutStorageAndroid", c0145a32);
        com.roblox.client.flags.a.C0145a c0145a33 = new com.roblox.client.flags.a.C0145a("EnableToSwitchToSettingsAppWithRouteAndroid", bool, false);
        this.F0 = c0145a33;
        f6("EnableToSwitchToSettingsAppWithRouteAndroid", c0145a33);
        com.roblox.client.flags.a.C0145a c0145a34 = new com.roblox.client.flags.a.C0145a("AndroidTrackingToggleEnabled", bool, true);
        this.G0 = c0145a34;
        f6("AndroidTrackingToggleEnabled", c0145a34);
        com.roblox.client.flags.a.C0145a c0145a35 = new com.roblox.client.flags.a.C0145a("ExposeAppSuspended2", bool, true);
        this.H0 = c0145a35;
        f6("ExposeAppSuspended2", c0145a35);
        com.roblox.client.flags.a.C0145a c0145a36 = new com.roblox.client.flags.a.C0145a("EnableAndroidAssertDialog", bool, false);
        this.I0 = c0145a36;
        f6("EnableAndroidAssertDialog", c0145a36);
        com.roblox.client.flags.a.C0145a c0145a37 = new com.roblox.client.flags.a.C0145a("CrashWhenFlagsNotLoaded", bool, true);
        this.J0 = c0145a37;
        f6("CrashWhenFlagsNotLoaded", c0145a37);
        com.roblox.client.flags.a.C0145a c0145a38 = new com.roblox.client.flags.a.C0145a("PermissionsProtocolAndroidDisableSpecialHandling", bool, true);
        this.K0 = c0145a38;
        f6("PermissionsProtocolAndroidDisableSpecialHandling", c0145a38);
        com.roblox.client.flags.a.C0145a c0145a39 = new com.roblox.client.flags.a.C0145a("DisableAndroidAppsflyerFirstPlayerEvent", bool, true);
        this.L0 = c0145a39;
        f6("DisableAndroidAppsflyerFirstPlayerEvent", c0145a39);
        com.roblox.client.flags.a.C0145a c0145a40 = new com.roblox.client.flags.a.C0145a("DisableAndroidAppsflyerPlayCompleteEvent", bool, true);
        this.M0 = c0145a40;
        f6("DisableAndroidAppsflyerPlayCompleteEvent", c0145a40);
        com.roblox.client.flags.a.C0145a c0145a41 = new com.roblox.client.flags.a.C0145a("DisableAndroidAppsflyerRetentionEvent", bool, true);
        this.N0 = c0145a41;
        f6("DisableAndroidAppsflyerRetentionEvent", c0145a41);
        com.roblox.client.flags.a.C0145a c0145a42 = new com.roblox.client.flags.a.C0145a("EnableAndroidAppsflyerCustomerUserID", bool, true);
        this.O0 = c0145a42;
        f6("EnableAndroidAppsflyerCustomerUserID", c0145a42);
        com.roblox.client.flags.a.C0145a c0145a43 = new com.roblox.client.flags.a.C0145a("EnableGrantPendingPurchasesRefactor", bool, false);
        this.P0 = c0145a43;
        f6("EnableGrantPendingPurchasesRefactor", c0145a43);
        com.roblox.client.flags.a.C0145a c0145a44 = new com.roblox.client.flags.a.C0145a("AndroidFixKeyboardScreenRotation2", bool, false);
        this.Q0 = c0145a44;
        f6("AndroidFixKeyboardScreenRotation2", c0145a44);
        com.roblox.client.flags.a.C0145a c0145a45 = new com.roblox.client.flags.a.C0145a("AndroidAppChatPushSupportsGuid", bool, true);
        this.R0 = c0145a45;
        f6("AndroidAppChatPushSupportsGuid", c0145a45);
        com.roblox.client.flags.a.C0145a c0145a46 = new com.roblox.client.flags.a.C0145a("EnableReferredByPlayerIdAndroid", bool, true);
        this.S0 = c0145a46;
        f6("EnableReferredByPlayerIdAndroid", c0145a46);
        com.roblox.client.flags.a.C0145a c0145a47 = new com.roblox.client.flags.a.C0145a("EnableAndroidBinaryChannelsLogging", bool, false);
        this.T0 = c0145a47;
        f6("EnableAndroidBinaryChannelsLogging", c0145a47);
        com.roblox.client.flags.a.b bVar26 = new com.roblox.client.flags.a.b("AndroidBinaryChannelsLoggingThrottlingHundredthPercentage", 0, false);
        this.U0 = bVar26;
        f6("AndroidBinaryChannelsLoggingThrottlingHundredthPercentage", bVar26);
        com.roblox.client.flags.a.c cVar6 = new com.roblox.client.flags.a.c("AndroidSoftwareKeyboardOpenConfirmationTimeMs", 250L, false);
        this.V0 = cVar6;
        f6("AndroidSoftwareKeyboardOpenConfirmationTimeMs", cVar6);
        com.roblox.client.flags.a.C0145a c0145a48 = new com.roblox.client.flags.a.C0145a("AndroidGestureMultitouch", bool, false);
        this.W0 = c0145a48;
        f6("AndroidGestureMultitouch", c0145a48);
        com.roblox.client.flags.a.b bVar27 = new com.roblox.client.flags.a.b("AndroidAssetReadLoggingThrottleHundredthsPercent", 0, false);
        this.X0 = bVar27;
        f6("AndroidAssetReadLoggingThrottleHundredthsPercent", bVar27);
        com.roblox.client.flags.a.C0145a c0145a49 = new com.roblox.client.flags.a.C0145a("AndroidLogAssetReads", bool, false);
        this.Y0 = c0145a49;
        f6("AndroidLogAssetReads", c0145a49);
        com.roblox.client.flags.a.C0145a c0145a50 = new com.roblox.client.flags.a.C0145a("MoveNotificationManagerRemoveObserverFromPauseToStop2", bool, true);
        this.Z0 = c0145a50;
        f6("MoveNotificationManagerRemoveObserverFromPauseToStop2", c0145a50);
        com.roblox.client.flags.a.C0145a c0145a51 = new com.roblox.client.flags.a.C0145a("InternalForceConsumePlayPointsOOAP2", bool, false);
        this.f5270a1 = c0145a51;
        f6("InternalForceConsumePlayPointsOOAP2", c0145a51);
        com.roblox.client.flags.a.C0145a c0145a52 = new com.roblox.client.flags.a.C0145a("EnableEnhancedClientMetricsForGooglePurchaseFlowV2", bool, false);
        this.f5277b1 = c0145a52;
        f6("EnableEnhancedClientMetricsForGooglePurchaseFlowV2", c0145a52);
        com.roblox.client.flags.a.C0145a c0145a53 = new com.roblox.client.flags.a.C0145a("FeatureDeliverySendUserId", bool, false);
        this.f5285c1 = c0145a53;
        f6("FeatureDeliverySendUserId", c0145a53);
        com.roblox.client.flags.a.b bVar28 = new com.roblox.client.flags.a.b("FeatureDeliveryLoggingAndroidThrottlingHundredthPercentage", 0, false);
        this.f5293d1 = bVar28;
        f6("FeatureDeliveryLoggingAndroidThrottlingHundredthPercentage", bVar28);
        com.roblox.client.flags.a.C0145a c0145a54 = new com.roblox.client.flags.a.C0145a("DownloadPersonaSDKImmediately", bool, false);
        this.f5301e1 = c0145a54;
        f6("DownloadPersonaSDKImmediately", c0145a54);
        com.roblox.client.flags.a.b bVar29 = new com.roblox.client.flags.a.b("SkipReportingIsolatedProcessAsInferredCrashReportingThrottleHundredthPercent", 0, false);
        this.f5309f1 = bVar29;
        f6("SkipReportingIsolatedProcessAsInferredCrashReportingThrottleHundredthPercent", bVar29);
        com.roblox.client.flags.a.C0145a c0145a55 = new com.roblox.client.flags.a.C0145a("UpdateRetryAttemptCountBeforeUpload", bool, true);
        this.f5317g1 = c0145a55;
        f6("UpdateRetryAttemptCountBeforeUpload", c0145a55);
        com.roblox.client.flags.a.C0145a c0145a56 = new com.roblox.client.flags.a.C0145a("UseUrlEncodedStringForEventUpload", bool, true);
        this.f5325h1 = c0145a56;
        f6("UseUrlEncodedStringForEventUpload", c0145a56);
        com.roblox.client.flags.a.b bVar30 = new com.roblox.client.flags.a.b("EventUploadBatchSize", 10, false);
        this.f5333i1 = bVar30;
        f6("EventUploadBatchSize", bVar30);
        com.roblox.client.flags.a.C0145a c0145a57 = new com.roblox.client.flags.a.C0145a("NotificationEnableDuplicateNotificationIdMonitoring", bool, false);
        this.f5341j1 = c0145a57;
        f6("NotificationEnableDuplicateNotificationIdMonitoring", c0145a57);
        com.roblox.client.flags.a.b bVar31 = new com.roblox.client.flags.a.b("NotificationPastNotificationIdsCount", 100, false);
        this.f5349k1 = bVar31;
        f6("NotificationPastNotificationIdsCount", bVar31);
        com.roblox.client.flags.a.C0145a c0145a58 = new com.roblox.client.flags.a.C0145a("EnableDeepLinkWhitelist", bool, false);
        this.f5357l1 = c0145a58;
        f6("EnableDeepLinkWhitelist", c0145a58);
        com.roblox.client.flags.a.i iVar21 = new com.roblox.client.flags.a.i("DeepLinkWhitelist", "https://www.roblox.com/commerce/app-redirect", false);
        this.f5365m1 = iVar21;
        f6("DeepLinkWhitelist", iVar21);
        com.roblox.client.flags.a.C0145a c0145a59 = new com.roblox.client.flags.a.C0145a("EnableAppStartFunnelEvents", bool, true);
        this.f5373n1 = c0145a59;
        f6("EnableAppStartFunnelEvents", c0145a59);
        com.roblox.client.flags.a.C0145a c0145a60 = new com.roblox.client.flags.a.C0145a("GmasdkAdReportUnrequestedAd", bool, false);
        this.f5381o1 = c0145a60;
        f6("GmasdkAdReportUnrequestedAd", c0145a60);
        com.roblox.client.flags.a.b bVar32 = new com.roblox.client.flags.a.b("GmaSdkRewardedVideoControlsFadeDelayMs", 3000, false);
        this.f5389p1 = bVar32;
        f6("GmaSdkRewardedVideoControlsFadeDelayMs", bVar32);
        com.roblox.client.flags.a.b bVar33 = new com.roblox.client.flags.a.b("GmaSdkDelayedExitDurationMs", numValueOf, false);
        this.f5397q1 = bVar33;
        f6("GmaSdkDelayedExitDurationMs", bVar33);
        com.roblox.client.flags.a.b bVar34 = new com.roblox.client.flags.a.b("GmasdkRewardCountdownMessageRetentionMsAndroid", 3000, false);
        this.f5405r1 = bVar34;
        f6("GmasdkRewardCountdownMessageRetentionMsAndroid", bVar34);
        com.roblox.client.flags.a.C0145a c0145a61 = new com.roblox.client.flags.a.C0145a("GmaSdkTopRightCloseButton", bool, false);
        this.f5413s1 = c0145a61;
        f6("GmaSdkTopRightCloseButton", c0145a61);
        com.roblox.client.flags.a.C0145a c0145a62 = new com.roblox.client.flags.a.C0145a("LinkingProtocolNewMessageBus", bool, true);
        this.f5421t1 = c0145a62;
        f6("LinkingProtocolNewMessageBus", c0145a62);
        com.roblox.client.flags.a.C0145a c0145a63 = new com.roblox.client.flags.a.C0145a("EnablePushNotificationSettingsMethodsForAndroid", bool, true);
        this.f5429u1 = c0145a63;
        f6("EnablePushNotificationSettingsMethodsForAndroid", c0145a63);
        com.roblox.client.flags.a.C0145a c0145a64 = new com.roblox.client.flags.a.C0145a("EnableSpaceTelemetry", bool, true);
        this.f5437v1 = c0145a64;
        f6("EnableSpaceTelemetry", c0145a64);
        com.roblox.client.flags.a.i iVar22 = new com.roblox.client.flags.a.i("EUDSAReportBaseUrlAndroid", "https://www.roblox.com/illegal-content-reporting?contentURL=%s", false);
        this.f5445w1 = iVar22;
        f6("EUDSAReportBaseUrlAndroid", iVar22);
        com.roblox.client.flags.a.C0145a c0145a65 = new com.roblox.client.flags.a.C0145a("IsUrlRegisteredNewRequestResponse", bool, true);
        this.f5452x1 = c0145a65;
        f6("IsUrlRegisteredNewRequestResponse", c0145a65);
        com.roblox.client.flags.a.C0145a c0145a66 = new com.roblox.client.flags.a.C0145a("GmasdkUseDeferredInstall2", bool, false);
        this.f5459y1 = c0145a66;
        f6("GmasdkUseDeferredInstall2", c0145a66);
        com.roblox.client.flags.a.C0145a c0145a67 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocTuning", bool, true);
        this.f5467z1 = c0145a67;
        f6("AndroidArm32MimallocTuning", c0145a67);
        com.roblox.client.flags.a.C0145a c0145a68 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocReserveOsMemory512M", bool, true);
        this.A1 = c0145a68;
        f6("AndroidArm32MimallocReserveOsMemory512M", c0145a68);
        com.roblox.client.flags.a.C0145a c0145a69 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocReserveOsMemory768M", bool, true);
        this.B1 = c0145a69;
        f6("AndroidArm32MimallocReserveOsMemory768M", c0145a69);
        com.roblox.client.flags.a.C0145a c0145a70 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocReserveOsMemory1024M", bool, true);
        this.C1 = c0145a70;
        f6("AndroidArm32MimallocReserveOsMemory1024M", c0145a70);
        com.roblox.client.flags.a.C0145a c0145a71 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocLimitOsAlloc", bool, true);
        this.D1 = c0145a71;
        f6("AndroidArm32MimallocLimitOsAlloc", c0145a71);
        com.roblox.client.flags.a.C0145a c0145a72 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocDisableEagerCommit", bool, true);
        this.E1 = c0145a72;
        f6("AndroidArm32MimallocDisableEagerCommit", c0145a72);
        com.roblox.client.flags.a.C0145a c0145a73 = new com.roblox.client.flags.a.C0145a("AndroidArm32MimallocDisableArenaEagerCommit", bool, true);
        this.F1 = c0145a73;
        f6("AndroidArm32MimallocDisableArenaEagerCommit", c0145a73);
        com.roblox.client.flags.a.C0145a c0145a74 = new com.roblox.client.flags.a.C0145a("IdentityProtocolConstructLauncherInternally", bool, true);
        this.G1 = c0145a74;
        f6("IdentityProtocolConstructLauncherInternally", c0145a74);
        com.roblox.client.flags.a.b bVar35 = new com.roblox.client.flags.a.b("GmasdkMaxScreenHoldDurationMs", numValueOf, false);
        this.H1 = bVar35;
        f6("GmasdkMaxScreenHoldDurationMs", bVar35);
        com.roblox.client.flags.a.C0145a c0145a75 = new com.roblox.client.flags.a.C0145a("AndroidTestEnableTestDeviceName", bool, false);
        this.I1 = c0145a75;
        f6("AndroidTestEnableTestDeviceName", c0145a75);
        com.roblox.client.flags.a.i iVar23 = new com.roblox.client.flags.a.i("GmaSdkAppPromoAdTypeString", "AppPromo", false);
        this.J1 = iVar23;
        f6("GmaSdkAppPromoAdTypeString", iVar23);
        com.roblox.client.flags.a.b bVar36 = new com.roblox.client.flags.a.b("GoogleAdViewHeartbeatIntervalMs", 1000, false);
        this.K1 = bVar36;
        f6("GoogleAdViewHeartbeatIntervalMs", bVar36);
        com.roblox.client.flags.a.b bVar37 = new com.roblox.client.flags.a.b("GoogleAdViewHeartbeatCount", 1, false);
        this.L1 = bVar37;
        f6("GoogleAdViewHeartbeatCount", bVar37);
        com.roblox.client.flags.a.b bVar38 = new com.roblox.client.flags.a.b("AdsCtrDebuggingLoggingThrottleHundredthsPercent", 0, false);
        this.M1 = bVar38;
        f6("AdsCtrDebuggingLoggingThrottleHundredthsPercent", bVar38);
        com.roblox.client.flags.a.b bVar39 = new com.roblox.client.flags.a.b("EndCardTelemetryThrottleHundredthsPercent", 0, false);
        this.N1 = bVar39;
        f6("EndCardTelemetryThrottleHundredthsPercent", bVar39);
        com.roblox.client.flags.a.C0145a c0145a76 = new com.roblox.client.flags.a.C0145a("MoveIsFreshInstall", bool, false);
        this.O1 = c0145a76;
        f6("MoveIsFreshInstall", c0145a76);
        com.roblox.client.flags.a.C0145a c0145a77 = new com.roblox.client.flags.a.C0145a("EnableFullDiskUsageTelemetry", bool, false);
        this.P1 = c0145a77;
        f6("EnableFullDiskUsageTelemetry", c0145a77);
        com.roblox.client.flags.a.C0145a c0145a78 = new com.roblox.client.flags.a.C0145a("UseAndroidGooglePaymentsProtocol6", bool, false);
        this.Q1 = c0145a78;
        f6("UseAndroidGooglePaymentsProtocol6", c0145a78);
        com.roblox.client.flags.a.C0145a c0145a79 = new com.roblox.client.flags.a.C0145a("UseAndroidGooglePaymentsProtocolForGrantPendingPurchases3", bool, false);
        this.R1 = c0145a79;
        f6("UseAndroidGooglePaymentsProtocolForGrantPendingPurchases3", c0145a79);
        com.roblox.client.flags.a.C0145a c0145a80 = new com.roblox.client.flags.a.C0145a("UseAndroidSamsungPaymentsProtocol5", bool, false);
        this.S1 = c0145a80;
        f6("UseAndroidSamsungPaymentsProtocol5", c0145a80);
        com.roblox.client.flags.a.c cVar7 = new com.roblox.client.flags.a.c("GmaSdkGetQueryInfoTimeoutInSeconds", 3L, false);
        this.T1 = cVar7;
        f6("GmaSdkGetQueryInfoTimeoutInSeconds", cVar7);
        com.roblox.client.flags.a.c cVar8 = new com.roblox.client.flags.a.c("GmaSdkDestroyTimeoutInSeconds", 3L, false);
        this.U1 = cVar8;
        f6("GmaSdkDestroyTimeoutInSeconds", cVar8);
        com.roblox.client.flags.a.c cVar9 = new com.roblox.client.flags.a.c("GmaSdkMakeAdRequestWithStringTimeoutInSeconds", 3L, false);
        this.V1 = cVar9;
        f6("GmaSdkMakeAdRequestWithStringTimeoutInSeconds", cVar9);
        com.roblox.client.flags.a.b bVar40 = new com.roblox.client.flags.a.b("IsolatedGmaSdkBindPriority", 0, false);
        this.W1 = bVar40;
        f6("IsolatedGmaSdkBindPriority", bVar40);
        com.roblox.client.flags.a.C0145a c0145a81 = new com.roblox.client.flags.a.C0145a("DFFlagSaveMicroProfileScreenshotsInExternalStorage", bool, false);
        this.X1 = c0145a81;
        f6("DFFlagSaveMicroProfileScreenshotsInExternalStorage", c0145a81);
        com.roblox.client.flags.a.C0145a c0145a82 = new com.roblox.client.flags.a.C0145a("EnableRefreshIntegrityTokenProvider", bool, false);
        this.Y1 = c0145a82;
        f6("EnableRefreshIntegrityTokenProvider", c0145a82);
        com.roblox.client.flags.a.C0145a c0145a83 = new com.roblox.client.flags.a.C0145a("DetectUnusualLateNativeActivity", bool, true);
        this.Z1 = c0145a83;
        f6("DetectUnusualLateNativeActivity", c0145a83);
        com.roblox.client.flags.a.C0145a c0145a84 = new com.roblox.client.flags.a.C0145a("VideoCaptureEnableAndroidLocalSave2", bool, false);
        this.f5271a2 = c0145a84;
        f6("VideoCaptureEnableAndroidLocalSave2", c0145a84);
        com.roblox.client.flags.a.C0145a c0145a85 = new com.roblox.client.flags.a.C0145a("EnableMagicLoginAndroidDebug", bool, false);
        this.f5278b2 = c0145a85;
        f6("EnableMagicLoginAndroidDebug", c0145a85);
        Integer numValueOf2 = Integer.valueOf(BacktraceMetrics.defaultTimeBetweenRetriesMs);
        com.roblox.client.flags.a.b bVar41 = new com.roblox.client.flags.a.b("MagicLoginSocketTimeout", numValueOf2, false);
        this.f5286c2 = bVar41;
        f6("MagicLoginSocketTimeout", bVar41);
        com.roblox.client.flags.a.C0145a c0145a86 = new com.roblox.client.flags.a.C0145a("UseSamsungPaymentSandboxTestMode", bool, false);
        this.f5294d2 = c0145a86;
        f6("UseSamsungPaymentSandboxTestMode", c0145a86);
        com.roblox.client.flags.a.C0145a c0145a87 = new com.roblox.client.flags.a.C0145a("VideoCaptureEnableAndroidShare", bool, true);
        this.f5302e2 = c0145a87;
        f6("VideoCaptureEnableAndroidShare", c0145a87);
        com.roblox.client.flags.a.C0145a c0145a88 = new com.roblox.client.flags.a.C0145a("EnableMainActivityStartTimeLogging", bool, true);
        this.f5310f2 = c0145a88;
        f6("EnableMainActivityStartTimeLogging", c0145a88);
        com.roblox.client.flags.a.C0145a c0145a89 = new com.roblox.client.flags.a.C0145a("EnableOnDemandModuleCheckOnAppStartup", bool, true);
        this.f5318g2 = c0145a89;
        f6("EnableOnDemandModuleCheckOnAppStartup", c0145a89);
        com.roblox.client.flags.a.C0145a c0145a90 = new com.roblox.client.flags.a.C0145a("AndroidHapticProtocolUpdateStateWithJNI", bool, false);
        this.f5326h2 = c0145a90;
        f6("AndroidHapticProtocolUpdateStateWithJNI", c0145a90);
        com.roblox.client.flags.a.C0145a c0145a91 = new com.roblox.client.flags.a.C0145a("BeginScheduledFlagFetch5", bool, true);
        this.f5334i2 = c0145a91;
        f6("BeginScheduledFlagFetch5", c0145a91);
        com.roblox.client.flags.a.C0145a c0145a92 = new com.roblox.client.flags.a.C0145a("EnableCachedFlagVersionBBackgroundFlush", bool, true);
        this.f5342j2 = c0145a92;
        f6("EnableCachedFlagVersionBBackgroundFlush", c0145a92);
        com.roblox.client.flags.a.C0145a c0145a93 = new com.roblox.client.flags.a.C0145a("UsePersistentFlagCacheStorage", bool, true);
        this.f5350k2 = c0145a93;
        f6("UsePersistentFlagCacheStorage", c0145a93);
        com.roblox.client.flags.a.C0145a c0145a94 = new com.roblox.client.flags.a.C0145a("LogCookieManagerInit", bool, true);
        this.f5358l2 = c0145a94;
        f6("LogCookieManagerInit", c0145a94);
        com.roblox.client.flags.a.c cVar10 = new com.roblox.client.flags.a.c("CustomRewardedVideoCallToActionTimingMS", 0L, false);
        this.f5366m2 = cVar10;
        f6("CustomRewardedVideoCallToActionTimingMS", cVar10);
        com.roblox.client.flags.a.C0145a c0145a95 = new com.roblox.client.flags.a.C0145a("LogScheduledFlagFetchTask", bool, true);
        this.f5374n2 = c0145a95;
        f6("LogScheduledFlagFetchTask", c0145a95);
        com.roblox.client.flags.a.C0145a c0145a96 = new com.roblox.client.flags.a.C0145a("EnableLazyRetryLayoutInflation", bool, false);
        this.f5382o2 = c0145a96;
        f6("EnableLazyRetryLayoutInflation", c0145a96);
        com.roblox.client.flags.a.C0145a c0145a97 = new com.roblox.client.flags.a.C0145a("DeferAppSettingsCacheWrite2", bool, false);
        this.f5390p2 = c0145a97;
        f6("DeferAppSettingsCacheWrite2", c0145a97);
        com.roblox.client.flags.a.b bVar42 = new com.roblox.client.flags.a.b("DeferAppSettingTimerInMs", 20000, false);
        this.f5398q2 = bVar42;
        f6("DeferAppSettingTimerInMs", bVar42);
        com.roblox.client.flags.a.d dVar = new com.roblox.client.flags.a.d("EnableRedirectLegacyRatingPromptToGoogleNativePrompt", bool, true);
        this.f5406r2 = dVar;
        f6("EnableRedirectLegacyRatingPromptToGoogleNativePrompt", dVar);
        com.roblox.client.flags.a.d dVar2 = new com.roblox.client.flags.a.d("EnableLegacyRatingPromptNewDesign", bool, true);
        this.f5414s2 = dVar2;
        f6("EnableLegacyRatingPromptNewDesign", dVar2);
        com.roblox.client.flags.a.d dVar3 = new com.roblox.client.flags.a.d("DisableLegacyRatingPromptSubheader", bool, true);
        this.f5422t2 = dVar3;
        f6("DisableLegacyRatingPromptSubheader", dVar3);
        com.roblox.client.flags.a.d dVar4 = new com.roblox.client.flags.a.d("EnableRedirectLegacyRatingPromptToSurvey", bool, true);
        this.f5430u2 = dVar4;
        f6("EnableRedirectLegacyRatingPromptToSurvey", dVar4);
        com.roblox.client.flags.a.d dVar5 = new com.roblox.client.flags.a.d("DisableLegacyRatingPrompt", bool, true);
        this.f5438v2 = dVar5;
        f6("DisableLegacyRatingPrompt", dVar5);
        com.roblox.client.flags.a.g gVar = new com.roblox.client.flags.a.g("LegacyRatingPromptSurveyUrl", "https://survey.roblox.com/jfe/form/SV_9XitwSm104jB4PQ", false);
        this.f5446w2 = gVar;
        f6("LegacyRatingPromptSurveyUrl", gVar);
        com.roblox.client.flags.a.d dVar6 = new com.roblox.client.flags.a.d("EnableClassicLauncherIconAndroid", bool, true);
        this.f5453x2 = dVar6;
        f6("EnableClassicLauncherIconAndroid", dVar6);
        com.roblox.client.flags.a.d dVar7 = new com.roblox.client.flags.a.d("EnableSetAppIconAndroid", bool, true);
        this.f5460y2 = dVar7;
        f6("EnableSetAppIconAndroid", dVar7);
        com.roblox.client.flags.a.d dVar8 = new com.roblox.client.flags.a.d("EnableCleanUpHalloweenIconAndroid", bool, true);
        this.f5468z2 = dVar8;
        f6("EnableCleanUpHalloweenIconAndroid", dVar8);
        com.roblox.client.flags.a.d dVar9 = new com.roblox.client.flags.a.d("EnableClassicIconChangedDialogAndroid", bool, true);
        this.A2 = dVar9;
        f6("EnableClassicIconChangedDialogAndroid", dVar9);
        com.roblox.client.flags.a.f fVar = new com.roblox.client.flags.a.f("AndroidClassicLauncherIconTelemetryThrottlingPercentage", numValueOf2, false);
        this.B2 = fVar;
        f6("AndroidClassicLauncherIconTelemetryThrottlingPercentage", fVar);
        com.roblox.client.flags.a.d dVar10 = new com.roblox.client.flags.a.d("EnableAppLaunchFirstInstallTime", bool, true);
        this.C2 = dVar10;
        f6("EnableAppLaunchFirstInstallTime", dVar10);
        com.roblox.client.flags.a.d dVar11 = new com.roblox.client.flags.a.d("EnableBaselineProfileVerification", bool, true);
        this.D2 = dVar11;
        f6("EnableBaselineProfileVerification", dVar11);
        com.roblox.client.flags.a.d dVar12 = new com.roblox.client.flags.a.d("EnableJavaCrashClientCrashTelemetry", bool, true);
        this.E2 = dVar12;
        f6("EnableJavaCrashClientCrashTelemetry", dVar12);
        com.roblox.client.flags.a.d dVar13 = new com.roblox.client.flags.a.d("CollectLogcatOnNativeCrashAndroid", bool, true);
        this.F2 = dVar13;
        f6("CollectLogcatOnNativeCrashAndroid", dVar13);
        com.roblox.client.flags.a.d dVar14 = new com.roblox.client.flags.a.d("EnableGameActivity12", bool, true);
        this.G2 = dVar14;
        f6("EnableGameActivity12", dVar14);
        com.roblox.client.flags.a.d dVar15 = new com.roblox.client.flags.a.d("EnableGameActivityParityFixes", bool, true);
        this.H2 = dVar15;
        f6("EnableGameActivityParityFixes", dVar15);
        com.roblox.client.flags.a.d dVar16 = new com.roblox.client.flags.a.d("EnableHasRobloxSubscriptionParse", bool, true);
        this.I2 = dVar16;
        f6("EnableHasRobloxSubscriptionParse", dVar16);
        com.roblox.client.flags.a.d dVar17 = new com.roblox.client.flags.a.d("EnableToastMsgInGActivity", bool, true);
        this.J2 = dVar17;
        f6("EnableToastMsgInGActivity", dVar17);
        com.roblox.client.flags.a.d dVar18 = new com.roblox.client.flags.a.d("EnableAndroidLiveThemeUpdate", bool, true);
        this.K2 = dVar18;
        f6("EnableAndroidLiveThemeUpdate", dVar18);
        com.roblox.client.flags.a.d dVar19 = new com.roblox.client.flags.a.d("EnableRetryDialogTelemetry", bool, false);
        this.L2 = dVar19;
        f6("EnableRetryDialogTelemetry", dVar19);
        com.roblox.client.flags.a.d dVar20 = new com.roblox.client.flags.a.d("DisablePasswordCredentialRegistrationOnTv", bool, true);
        this.M2 = dVar20;
        f6("DisablePasswordCredentialRegistrationOnTv", dVar20);
        com.roblox.client.flags.a.d dVar21 = new com.roblox.client.flags.a.d("EnableMinApiLevelCheckForCredentialManagerOnTv", bool, true);
        this.N2 = dVar21;
        f6("EnableMinApiLevelCheckForCredentialManagerOnTv", dVar21);
        com.roblox.client.flags.a.d dVar22 = new com.roblox.client.flags.a.d("EnableAppsFlyerInitAfterFlagCache", bool2, true);
        this.O2 = dVar22;
        f6("EnableAppsFlyerInitAfterFlagCache", dVar22);
        com.roblox.client.flags.a.d dVar23 = new com.roblox.client.flags.a.d("EnableDLICBridgeAndroid", bool, true);
        this.P2 = dVar23;
        f6("EnableDLICBridgeAndroid", dVar23);
        com.roblox.client.flags.a.d dVar24 = new com.roblox.client.flags.a.d("EnableDLICInternalIngressSeeding", bool, true);
        this.Q2 = dVar24;
        f6("EnableDLICInternalIngressSeeding", dVar24);
        com.roblox.client.flags.a.d dVar25 = new com.roblox.client.flags.a.d("EnableDLICSeedAndroidWebView", bool, false);
        this.R2 = dVar25;
        f6("EnableDLICSeedAndroidWebView", dVar25);
        com.roblox.client.flags.a.d dVar26 = new com.roblox.client.flags.a.d("EnableDLICReportReceivedUnifyAndroid", bool, true);
        this.S2 = dVar26;
        f6("EnableDLICReportReceivedUnifyAndroid", dVar26);
        com.roblox.client.flags.a.d dVar27 = new com.roblox.client.flags.a.d("EnableExternalOriginOnlyUrlRegistration", bool, false);
        this.T2 = dVar27;
        f6("EnableExternalOriginOnlyUrlRegistration", dVar27);
        com.roblox.client.flags.a.d dVar28 = new com.roblox.client.flags.a.d("EnableDeferredDeeplinkResolutionFallbackAndroid", bool2, true);
        this.U2 = dVar28;
        f6("EnableDeferredDeeplinkResolutionFallbackAndroid", dVar28);
        com.roblox.client.flags.a.d dVar29 = new com.roblox.client.flags.a.d("EnableDeeplinkCodeParamMergeAndroid", bool, true);
        this.V2 = dVar29;
        f6("EnableDeeplinkCodeParamMergeAndroid", dVar29);
        com.roblox.client.flags.a.d dVar30 = new com.roblox.client.flags.a.d("EnableDeeplinkCodeParamMergeBeforeSeedAndroid", bool, true);
        this.W2 = dVar30;
        f6("EnableDeeplinkCodeParamMergeBeforeSeedAndroid", dVar30);
        com.roblox.client.flags.a.d dVar31 = new com.roblox.client.flags.a.d("DropHeldDeeplinksAndroid", bool, false);
        this.X2 = dVar31;
        f6("DropHeldDeeplinksAndroid", dVar31);
        com.roblox.client.flags.a.d dVar32 = new com.roblox.client.flags.a.d("EnableOpenExternalBrowserDeepLinkAndroid", bool, true);
        this.Y2 = dVar32;
        f6("EnableOpenExternalBrowserDeepLinkAndroid", dVar32);
        com.roblox.client.flags.a.f fVar2 = new com.roblox.client.flags.a.f("DelayedAppsFlyerStartConsentBackstopSeconds", 600, false);
        this.Z2 = fVar2;
        f6("DelayedAppsFlyerStartConsentBackstopSeconds", fVar2);
        com.roblox.client.flags.a.f fVar3 = new com.roblox.client.flags.a.f("DelayedAppsFlyerStartEligibilityTtlSeconds", 2592000, false);
        this.f5272a3 = fVar3;
        f6("DelayedAppsFlyerStartEligibilityTtlSeconds", fVar3);
        com.roblox.client.flags.a.d dVar33 = new com.roblox.client.flags.a.d("EnableDelayedAppsFlyerStartAttributionBlock", bool2, true);
        this.f5279b3 = dVar33;
        f6("EnableDelayedAppsFlyerStartAttributionBlock", dVar33);
        com.roblox.client.flags.a.d dVar34 = new com.roblox.client.flags.a.d("EnableAndroidUnlockOrientation", bool, true);
        this.f5287c3 = dVar34;
        f6("EnableAndroidUnlockOrientation", dVar34);
        com.roblox.client.flags.a.d dVar35 = new com.roblox.client.flags.a.d("EnableAndroidUnlockOrientationTabletOnly", bool, true);
        this.f5295d3 = dVar35;
        f6("EnableAndroidUnlockOrientationTabletOnly", dVar35);
        com.roblox.client.flags.a.d dVar36 = new com.roblox.client.flags.a.d("EnableAndroidBinaryChannelDownloadTiming", bool, true);
        this.f5303e3 = dVar36;
        f6("EnableAndroidBinaryChannelDownloadTiming", dVar36);
        com.roblox.client.flags.a.d dVar37 = new com.roblox.client.flags.a.d("AndroidMouseLockButtonFix", bool, false);
        this.f5311f3 = dVar37;
        f6("AndroidMouseLockButtonFix", dVar37);
        com.roblox.client.flags.a.d dVar38 = new com.roblox.client.flags.a.d("TextBoxSelectableWhenNotEditable", bool, false);
        this.f5319g3 = dVar38;
        f6("TextBoxSelectableWhenNotEditable", dVar38);
        com.roblox.client.flags.a.d dVar39 = new com.roblox.client.flags.a.d("TextBoxTextEditableSignal", bool, false);
        this.f5327h3 = dVar39;
        f6("TextBoxTextEditableSignal", dVar39);
        com.roblox.client.flags.a.d dVar40 = new com.roblox.client.flags.a.d("AndroidTouchUnbufferedDispatch", bool, true);
        this.f5335i3 = dVar40;
        f6("AndroidTouchUnbufferedDispatch", dVar40);
        com.roblox.client.flags.a.d dVar41 = new com.roblox.client.flags.a.d("EnableNativeLibResolvePathTelemetry", bool, true);
        this.f5343j3 = dVar41;
        f6("EnableNativeLibResolvePathTelemetry", dVar41);
        com.roblox.client.flags.a.f fVar4 = new com.roblox.client.flags.a.f("NativeLibResolvePathTelemetryThrottlingHundredthPercentage", numValueOf2, false);
        this.f5351k3 = fVar4;
        f6("NativeLibResolvePathTelemetryThrottlingHundredthPercentage", fVar4);
        com.roblox.client.flags.a.d dVar42 = new com.roblox.client.flags.a.d("EnableFeatureDeliveryRetry", bool, true);
        this.f5359l3 = dVar42;
        f6("EnableFeatureDeliveryRetry", dVar42);
        com.roblox.client.flags.a.d dVar43 = new com.roblox.client.flags.a.d("DebugFeatureDeliveryUseFakeManager", bool, true);
        this.f5367m3 = dVar43;
        f6("DebugFeatureDeliveryUseFakeManager", dVar43);
        com.roblox.client.flags.a.d dVar44 = new com.roblox.client.flags.a.d("DeleteRoomDBEventsOnClientError", bool, true);
        this.f5375n3 = dVar44;
        f6("DeleteRoomDBEventsOnClientError", dVar44);
        com.roblox.client.flags.a.d dVar45 = new com.roblox.client.flags.a.d("EnablePinnedShortcutsOnHomeScreenAndroid4", bool, true);
        this.f5383o3 = dVar45;
        f6("EnablePinnedShortcutsOnHomeScreenAndroid4", dVar45);
        com.roblox.client.flags.a.g gVar2 = new com.roblox.client.flags.a.g("PinShortcutSilentManufacturers1", "huawei,xiaomi,oppo,vivo,realme", false);
        this.f5391p3 = gVar2;
        f6("PinShortcutSilentManufacturers1", gVar2);
        com.roblox.client.flags.a.d dVar46 = new com.roblox.client.flags.a.d("EnableShortcutStableTargetActivityAndroid2", bool, true);
        this.f5399q3 = dVar46;
        f6("EnableShortcutStableTargetActivityAndroid2", dVar46);
        com.roblox.client.flags.a.d dVar47 = new com.roblox.client.flags.a.d("EnableEdpPinnedShortcutsAndroid", bool, true);
        this.f5407r3 = dVar47;
        f6("EnableEdpPinnedShortcutsAndroid", dVar47);
        com.roblox.client.flags.a.d dVar48 = new com.roblox.client.flags.a.d("EnableRecreatePinShortcutCoroutine", bool, true);
        this.f5415s3 = dVar48;
        f6("EnableRecreatePinShortcutCoroutine", dVar48);
        com.roblox.client.flags.a.d dVar49 = new com.roblox.client.flags.a.d("EnableRecentlyPlayedWidgetAndroidShell6", bool, true);
        this.f5423t3 = dVar49;
        f6("EnableRecentlyPlayedWidgetAndroidShell6", dVar49);
        com.roblox.client.flags.a.d dVar50 = new com.roblox.client.flags.a.d("EnableRecentlyPlayedWidgetCounter", bool, true);
        this.f5431u3 = dVar50;
        f6("EnableRecentlyPlayedWidgetCounter", dVar50);
        com.roblox.client.flags.a.d dVar51 = new com.roblox.client.flags.a.d("EnableRecentlyPlayedWidgetOpenDeeplink", bool, true);
        this.f5439v3 = dVar51;
        f6("EnableRecentlyPlayedWidgetOpenDeeplink", dVar51);
        com.roblox.client.flags.a.d dVar52 = new com.roblox.client.flags.a.d("AndroidEnableFlushingTelemetryV1Events", bool, true);
        this.f5447w3 = dVar52;
        f6("AndroidEnableFlushingTelemetryV1Events", dVar52);
        com.roblox.client.flags.a.d dVar53 = new com.roblox.client.flags.a.d("AndroidEnableFlushingTelemetryV2Events", bool, true);
        this.f5454x3 = dVar53;
        f6("AndroidEnableFlushingTelemetryV2Events", dVar53);
        com.roblox.client.flags.a.d dVar54 = new com.roblox.client.flags.a.d("AndroidEnableTelemetryFlushWorker2", bool, true);
        this.f5461y3 = dVar54;
        f6("AndroidEnableTelemetryFlushWorker2", dVar54);
        com.roblox.client.flags.a.d dVar55 = new com.roblox.client.flags.a.d("EnableWebRtcOnDemandPathLoad", bool, true);
        this.f5469z3 = dVar55;
        f6("EnableWebRtcOnDemandPathLoad", dVar55);
        com.roblox.client.flags.a.f fVar5 = new com.roblox.client.flags.a.f("AndroidPinnedShortcutActionThrottlingPercentage", numValueOf2, false);
        this.A3 = fVar5;
        f6("AndroidPinnedShortcutActionThrottlingPercentage", fVar5);
        com.roblox.client.flags.a.d dVar56 = new com.roblox.client.flags.a.d("DebugForceShowEndCardAndroid", bool, false);
        this.B3 = dVar56;
        f6("DebugForceShowEndCardAndroid", dVar56);
        com.roblox.client.flags.a.f fVar6 = new com.roblox.client.flags.a.f("DebugEndCardDurationMsAndroid", 0, false);
        this.C3 = fVar6;
        f6("DebugEndCardDurationMsAndroid", fVar6);
        com.roblox.client.flags.a.d dVar57 = new com.roblox.client.flags.a.d("DebugHideEndCardIconAndroid", bool, false);
        this.D3 = dVar57;
        f6("DebugHideEndCardIconAndroid", dVar57);
        com.roblox.client.flags.a.d dVar58 = new com.roblox.client.flags.a.d("EnableNewLocalStorageTelemetry", bool, true);
        this.E3 = dVar58;
        f6("EnableNewLocalStorageTelemetry", dVar58);
        com.roblox.client.flags.a.d dVar59 = new com.roblox.client.flags.a.d("EnableCLI198900_2", bool, true);
        this.F3 = dVar59;
        f6("EnableCLI198900_2", dVar59);
        com.roblox.client.flags.a.f fVar7 = new com.roblox.client.flags.a.f("IsolatedAdsBacktraceCrashUploadPercent", 0, false);
        this.G3 = fVar7;
        f6("IsolatedAdsBacktraceCrashUploadPercent", fVar7);
        com.roblox.client.flags.a.f fVar8 = new com.roblox.client.flags.a.f("VersionBCacheStatusThrottlePercentage", 10, false);
        this.H3 = fVar8;
        f6("VersionBCacheStatusThrottlePercentage", fVar8);
        com.roblox.client.flags.a.f fVar9 = new com.roblox.client.flags.a.f("IsolatedAdsBacktraceAnrUploadPercent", 0, false);
        this.I3 = fVar9;
        f6("IsolatedAdsBacktraceAnrUploadPercent", fVar9);
        com.roblox.client.flags.a.f fVar10 = new com.roblox.client.flags.a.f("IsolatedAdsBacktraceAnrTimeoutMs", numValueOf, false);
        this.J3 = fVar10;
        f6("IsolatedAdsBacktraceAnrTimeoutMs", fVar10);
        com.roblox.client.flags.a.g gVar3 = new com.roblox.client.flags.a.g("AdCtaExternalExitActivitySuffix", "MarketDeepLinkHandlerActivity", false);
        this.K3 = gVar3;
        f6("AdCtaExternalExitActivitySuffix", gVar3);
        com.roblox.client.flags.a.d dVar60 = new com.roblox.client.flags.a.d("UseABCEndpoint", bool, true);
        this.L3 = dVar60;
        f6("UseABCEndpoint", dVar60);
        com.roblox.client.flags.a.d dVar61 = new com.roblox.client.flags.a.d("UseAndroidGooglePaymentsProtocolQueryPurchases", bool, true);
        this.M3 = dVar61;
        f6("UseAndroidGooglePaymentsProtocolQueryPurchases", dVar61);
        com.roblox.client.flags.a.d dVar62 = new com.roblox.client.flags.a.d("UseAndroidPaymentsProtocolSurfacePreparePaymentErrorMessages", bool, false);
        this.N3 = dVar62;
        f6("UseAndroidPaymentsProtocolSurfacePreparePaymentErrorMessages", dVar62);
        com.roblox.client.flags.a.d dVar63 = new com.roblox.client.flags.a.d("UseAndroidPaymentsProtocolThrobber", bool, true);
        this.O3 = dVar63;
        f6("UseAndroidPaymentsProtocolThrobber", dVar63);
        com.roblox.client.flags.a.d dVar64 = new com.roblox.client.flags.a.d("UseAndroidPaymentsProtocolThreadsafeSessionId", bool, true);
        this.P3 = dVar64;
        f6("UseAndroidPaymentsProtocolThreadsafeSessionId", dVar64);
        com.roblox.client.flags.a.d dVar65 = new com.roblox.client.flags.a.d("FixAndroidPaymentsProtocolPurchaseFinishedNpe", bool, true);
        this.Q3 = dVar65;
        f6("FixAndroidPaymentsProtocolPurchaseFinishedNpe", dVar65);
        com.roblox.client.flags.a.d dVar66 = new com.roblox.client.flags.a.d("AndroidPaymentsProtocolUsePurchaseListenerForUserCancellation", bool, true);
        this.R3 = dVar66;
        f6("AndroidPaymentsProtocolUsePurchaseListenerForUserCancellation", dVar66);
        com.roblox.client.flags.a.d dVar67 = new com.roblox.client.flags.a.d("EnableAndroidGooglePaymentsProtocolV2V2", bool, true);
        this.S3 = dVar67;
        f6("EnableAndroidGooglePaymentsProtocolV2V2", dVar67);
        com.roblox.client.flags.a.d dVar68 = new com.roblox.client.flags.a.d("EnableAndroidPaymentsProtocolPaymentSessionId", bool, true);
        this.T3 = dVar68;
        f6("EnableAndroidPaymentsProtocolPaymentSessionId", dVar68);
        com.roblox.client.flags.a.d dVar69 = new com.roblox.client.flags.a.d("EnableNativePurchaseWithContext", bool, true);
        this.U3 = dVar69;
        f6("EnableNativePurchaseWithContext", dVar69);
        com.roblox.client.flags.a.d dVar70 = new com.roblox.client.flags.a.d("FixAndroidWebDialogPaymentSessionId", bool, true);
        this.V3 = dVar70;
        f6("FixAndroidWebDialogPaymentSessionId", dVar70);
        com.roblox.client.flags.a.d dVar71 = new com.roblox.client.flags.a.d("FixSamsungWebDialogPaymentSessionId", bool, true);
        this.W3 = dVar71;
        f6("FixSamsungWebDialogPaymentSessionId", dVar71);
        com.roblox.client.flags.a.d dVar72 = new com.roblox.client.flags.a.d("FixSamsungWebFragmentPaymentSessionId", bool, true);
        this.X3 = dVar72;
        f6("FixSamsungWebFragmentPaymentSessionId", dVar72);
        com.roblox.client.flags.a.d dVar73 = new com.roblox.client.flags.a.d("BlackbirdSubscriptionOfferIdEnabled2", bool, false);
        this.Y3 = dVar73;
        f6("BlackbirdSubscriptionOfferIdEnabled2", dVar73);
        com.roblox.client.flags.a.d dVar74 = new com.roblox.client.flags.a.d("AndroidSubscriptionFailOnOfferIdNotFound", bool, false);
        this.Z3 = dVar74;
        f6("AndroidSubscriptionFailOnOfferIdNotFound", dVar74);
        com.roblox.client.flags.a.d dVar75 = new com.roblox.client.flags.a.d("BlackbirdEnableWebviewSubscriptionPurchaseGoogleV2", bool, false);
        this.f5273a4 = dVar75;
        f6("BlackbirdEnableWebviewSubscriptionPurchaseGoogleV2", dVar75);
        com.roblox.client.flags.a.f fVar11 = new com.roblox.client.flags.a.f("GmaSdkInitTimeoutInSeconds", 20, false);
        this.f5280b4 = fVar11;
        f6("GmaSdkInitTimeoutInSeconds", fVar11);
        com.roblox.client.flags.a.d dVar76 = new com.roblox.client.flags.a.d("EnableAppRatingPromptAndroidShell3", bool, true);
        this.f5288c4 = dVar76;
        f6("EnableAppRatingPromptAndroidShell3", dVar76);
        com.roblox.client.flags.a.d dVar77 = new com.roblox.client.flags.a.d("EnableAppRatingPromptSamsung", bool, false);
        this.f5296d4 = dVar77;
        f6("EnableAppRatingPromptSamsung", dVar77);
        com.roblox.client.flags.a.f fVar12 = new com.roblox.client.flags.a.f("AppRatingPromptErrorEventThrottlingHundredthPercentage", 0, false);
        this.f5304e4 = fVar12;
        f6("AppRatingPromptErrorEventThrottlingHundredthPercentage", fVar12);
        com.roblox.client.flags.a.d dVar78 = new com.roblox.client.flags.a.d("EnableGooglePlayGamesIntegration9", bool2, true);
        this.f5312f4 = dVar78;
        f6("EnableGooglePlayGamesIntegration9", dVar78);
        com.roblox.client.flags.a.d dVar79 = new com.roblox.client.flags.a.d("EnablePGSAnalytics3", bool2, true);
        this.f5320g4 = dVar79;
        f6("EnablePGSAnalytics3", dVar79);
        com.roblox.client.flags.a.d dVar80 = new com.roblox.client.flags.a.d("UseMinutesForPGSStreaks", bool, true);
        this.f5328h4 = dVar80;
        f6("UseMinutesForPGSStreaks", dVar80);
        com.roblox.client.flags.a.d dVar81 = new com.roblox.client.flags.a.d("PgsForceEnabled", bool, true);
        this.f5336i4 = dVar81;
        f6("PgsForceEnabled", dVar81);
        com.roblox.client.flags.a.d dVar82 = new com.roblox.client.flags.a.d("PgsExperimentEnabled2", bool, true);
        this.f5344j4 = dVar82;
        f6("PgsExperimentEnabled2", dVar82);
        com.roblox.client.flags.a.d dVar83 = new com.roblox.client.flags.a.d("PgsRolloutEnabled4", bool2, true);
        this.f5352k4 = dVar83;
        f6("PgsRolloutEnabled4", dVar83);
        com.roblox.client.flags.a.d dVar84 = new com.roblox.client.flags.a.d("UsesPgsModuleForCountryEligibility3", bool2, true);
        this.f5360l4 = dVar84;
        f6("UsesPgsModuleForCountryEligibility3", dVar84);
        com.roblox.client.flags.a.d dVar85 = new com.roblox.client.flags.a.d("PgsTreatmentActive", bool, true);
        this.f5368m4 = dVar85;
        f6("PgsTreatmentActive", dVar85);
        com.roblox.client.flags.a.f fVar13 = new com.roblox.client.flags.a.f("PgsExperimentPercent", 0, false);
        this.f5376n4 = fVar13;
        f6("PgsExperimentPercent", fVar13);
        com.roblox.client.flags.a.g gVar4 = new com.roblox.client.flags.a.g("PgsExperimentCountries", "ID,MX,GB,FR", false);
        this.f5384o4 = gVar4;
        f6("PgsExperimentCountries", gVar4);
        com.roblox.client.flags.a.g gVar5 = new com.roblox.client.flags.a.g("PgsRolloutCountries", "TH,IN,MX,BR,ID,JP,DE,GB,KR", false);
        this.f5392p4 = gVar5;
        f6("PgsRolloutCountries", gVar5);
        com.roblox.client.flags.a.d dVar86 = new com.roblox.client.flags.a.d("EnableAppAgeSignalsOnAndroid", bool, true);
        this.f5400q4 = dVar86;
        f6("EnableAppAgeSignalsOnAndroid", dVar86);
        com.roblox.client.flags.a.d dVar87 = new com.roblox.client.flags.a.d("AppAgeSignalsUseFakeManager", bool, true);
        this.f5408r4 = dVar87;
        f6("AppAgeSignalsUseFakeManager", dVar87);
        com.roblox.client.flags.a.g gVar6 = new com.roblox.client.flags.a.g("AppAgeSignalsFakeUserStatus", "VERIFIED", false);
        this.f5416s4 = gVar6;
        f6("AppAgeSignalsFakeUserStatus", gVar6);
        com.roblox.client.flags.a.f fVar14 = new com.roblox.client.flags.a.f("AppAgeSignalsFakeAgeLower", 18, false);
        this.f5424t4 = fVar14;
        f6("AppAgeSignalsFakeAgeLower", fVar14);
        com.roblox.client.flags.a.f fVar15 = new com.roblox.client.flags.a.f("AppAgeSignalsFakeAgeUpper", 99, false);
        this.f5432u4 = fVar15;
        f6("AppAgeSignalsFakeAgeUpper", fVar15);
        com.roblox.client.flags.a.d dVar88 = new com.roblox.client.flags.a.d("EnableAndroidShareViaFileProvider", bool, true);
        this.f5440v4 = dVar88;
        f6("EnableAndroidShareViaFileProvider", dVar88);
        com.roblox.client.flags.a.d dVar89 = new com.roblox.client.flags.a.d("EnableCookieManagerVersionB6", bool, true);
        this.f5448w4 = dVar89;
        f6("EnableCookieManagerVersionB6", dVar89);
        com.roblox.client.flags.a.f fVar16 = new com.roblox.client.flags.a.f("CookieVersionBLogoutBacktracePercentage", 5, false);
        this.f5455x4 = fVar16;
        f6("CookieVersionBLogoutBacktracePercentage", fVar16);
        com.roblox.client.flags.a.d dVar90 = new com.roblox.client.flags.a.d("HardcodeWebViewUserAgent", bool, true);
        this.f5462y4 = dVar90;
        f6("HardcodeWebViewUserAgent", dVar90);
        com.roblox.client.flags.a.d dVar91 = new com.roblox.client.flags.a.d("EnableWebViewCameraPermission", bool, true);
        this.f5470z4 = dVar91;
        f6("EnableWebViewCameraPermission", dVar91);
        com.roblox.client.flags.a.d dVar92 = new com.roblox.client.flags.a.d("EnableAndroidDevBranchConfiguration", bool, true);
        this.A4 = dVar92;
        f6("EnableAndroidDevBranchConfiguration", dVar92);
        com.roblox.client.flags.a.d dVar93 = new com.roblox.client.flags.a.d("EnableRegisterBackgroundPushSettingsReportingOnPush", bool, true);
        this.B4 = dVar93;
        f6("EnableRegisterBackgroundPushSettingsReportingOnPush", dVar93);
        com.roblox.client.flags.a.d dVar94 = new com.roblox.client.flags.a.d("DisablePauseSessionInPersonaFlow", bool, true);
        this.C4 = dVar94;
        f6("DisablePauseSessionInPersonaFlow", dVar94);
        com.roblox.client.flags.a.d dVar95 = new com.roblox.client.flags.a.d("EnablePasskeySilentUpgradeForAndroid", bool, true);
        this.D4 = dVar95;
        f6("EnablePasskeySilentUpgradeForAndroid", dVar95);
        com.roblox.client.flags.a.f fVar17 = new com.roblox.client.flags.a.f("ScheduledFlagFetchPeriodMinutes", Integer.valueOf(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE), false);
        this.E4 = fVar17;
        f6("ScheduledFlagFetchPeriodMinutes", fVar17);
        com.roblox.client.flags.a.f fVar18 = new com.roblox.client.flags.a.f("ScheduledFlagFetchPeriodFlexMinutes", 10, false);
        this.F4 = fVar18;
        f6("ScheduledFlagFetchPeriodFlexMinutes", fVar18);
        com.roblox.client.flags.a.d dVar96 = new com.roblox.client.flags.a.d("EnableAndroidHybridModuleTelemetry", bool, false);
        this.G4 = dVar96;
        f6("EnableAndroidHybridModuleTelemetry", dVar96);
        com.roblox.client.flags.a.d dVar97 = new com.roblox.client.flags.a.d("DisableAndroidDialogsHybridModule", bool, false);
        this.H4 = dVar97;
        f6("DisableAndroidDialogsHybridModule", dVar97);
        com.roblox.client.flags.a.d dVar98 = new com.roblox.client.flags.a.d("DisableAndroidAnalyticsHybridModule", bool, false);
        this.I4 = dVar98;
        f6("DisableAndroidAnalyticsHybridModule", dVar98);
        com.roblox.client.flags.a.d dVar99 = new com.roblox.client.flags.a.d("EnableNetworkStatusObserving", bool, true);
        this.J4 = dVar99;
        f6("EnableNetworkStatusObserving", dVar99);
        com.roblox.client.flags.a.d dVar100 = new com.roblox.client.flags.a.d("EnableConnectivityV2ForAndroid", bool, true);
        this.K4 = dVar100;
        f6("EnableConnectivityV2ForAndroid", dVar100);
        com.roblox.client.flags.a.d dVar101 = new com.roblox.client.flags.a.d("ConnectivityV2Metering", bool, true);
        this.L4 = dVar101;
        f6("ConnectivityV2Metering", dVar101);
        com.roblox.client.flags.a.d dVar102 = new com.roblox.client.flags.a.d("EnableSystemDialogHandlerInAndroid", bool, true);
        this.M4 = dVar102;
        f6("EnableSystemDialogHandlerInAndroid", dVar102);
        com.roblox.client.flags.a.d dVar103 = new com.roblox.client.flags.a.d("EnableDeviceDisplayHandlerInAndroid", bool, true);
        this.N4 = dVar103;
        f6("EnableDeviceDisplayHandlerInAndroid", dVar103);
        com.roblox.client.flags.a.d dVar104 = new com.roblox.client.flags.a.d("EnableDisplayWakeLock", bool, true);
        this.O4 = dVar104;
        f6("EnableDisplayWakeLock", dVar104);
        com.roblox.client.flags.a.d dVar105 = new com.roblox.client.flags.a.d("EnableAppPlatformQoSEmergencyOnAndroidStartup", bool, true);
        this.P4 = dVar105;
        f6("EnableAppPlatformQoSEmergencyOnAndroidStartup", dVar105);
        com.roblox.client.flags.a.d dVar106 = new com.roblox.client.flags.a.d("EnableInitHelperNativeWrappers", bool, true);
        this.Q4 = dVar106;
        f6("EnableInitHelperNativeWrappers", dVar106);
        com.roblox.client.flags.a.d dVar107 = new com.roblox.client.flags.a.d("EnableAdditionalTTIEvents", bool, true);
        this.R4 = dVar107;
        f6("EnableAdditionalTTIEvents", dVar107);
        com.roblox.client.flags.a.d dVar108 = new com.roblox.client.flags.a.d("EnableAttachBaseContextMilestone", bool, true);
        this.S4 = dVar108;
        f6("EnableAttachBaseContextMilestone", dVar108);
        com.roblox.client.flags.a.d dVar109 = new com.roblox.client.flags.a.d("EnableAndroidTTISetupMilestones", bool, true);
        this.T4 = dVar109;
        f6("EnableAndroidTTISetupMilestones", dVar109);
        com.roblox.client.flags.a.d dVar110 = new com.roblox.client.flags.a.d("RefreshAndroidCachedFlagsOnBackgroundFetch", bool, true);
        this.U4 = dVar110;
        f6("RefreshAndroidCachedFlagsOnBackgroundFetch", dVar110);
        com.roblox.client.flags.a.d dVar111 = new com.roblox.client.flags.a.d("EnableSendNotificationSettingsOnPushAck", bool, true);
        this.V4 = dVar111;
        f6("EnableSendNotificationSettingsOnPushAck", dVar111);
        com.roblox.client.flags.a.d dVar112 = new com.roblox.client.flags.a.d("RefreshRbxKeyboardAutofill2", bool, true);
        this.W4 = dVar112;
        f6("RefreshRbxKeyboardAutofill2", dVar112);
        com.roblox.client.flags.a.d dVar113 = new com.roblox.client.flags.a.d("EnableAndroidPasskeyAvailabilityPreflight", bool, true);
        this.X4 = dVar113;
        f6("EnableAndroidPasskeyAvailabilityPreflight", dVar113);
        com.roblox.client.flags.a.d dVar114 = new com.roblox.client.flags.a.d("FixKeyboardMinAdjustment", bool, true);
        this.Y4 = dVar114;
        f6("FixKeyboardMinAdjustment", dVar114);
        com.roblox.client.flags.a.d dVar115 = new com.roblox.client.flags.a.d("FixKeyboardPositionReportingOffset", bool, true);
        this.Z4 = dVar115;
        f6("FixKeyboardPositionReportingOffset", dVar115);
        com.roblox.client.flags.a.d dVar116 = new com.roblox.client.flags.a.d("VisiblePasswordIsText", bool, true);
        this.f5274a5 = dVar116;
        f6("VisiblePasswordIsText", dVar116);
        com.roblox.client.flags.a.d dVar117 = new com.roblox.client.flags.a.d("EnableAndroidSafeAreaInsetsInLuaApp", bool, true);
        this.f5281b5 = dVar117;
        f6("EnableAndroidSafeAreaInsetsInLuaApp", dVar117);
        com.roblox.client.flags.a.d dVar118 = new com.roblox.client.flags.a.d("EnableAndroidNavBarInSafeAreaInsets", bool, true);
        this.f5289c5 = dVar118;
        f6("EnableAndroidNavBarInSafeAreaInsets", dVar118);
        com.roblox.client.flags.a.d dVar119 = new com.roblox.client.flags.a.d("ExcludeKeyboardFromSafeAreaInsets", bool, true);
        this.f5297d5 = dVar119;
        f6("ExcludeKeyboardFromSafeAreaInsets", dVar119);
        com.roblox.client.flags.a.d dVar120 = new com.roblox.client.flags.a.d("AndroidConsumeContainerInsets", bool, true);
        this.f5305e5 = dVar120;
        f6("AndroidConsumeContainerInsets", dVar120);
        com.roblox.client.flags.a.d dVar121 = new com.roblox.client.flags.a.d("AndroidUseTypedWindowInsets", bool, true);
        this.f5313f5 = dVar121;
        f6("AndroidUseTypedWindowInsets", dVar121);
        com.roblox.client.flags.a.d dVar122 = new com.roblox.client.flags.a.d("AndroidKeyboardHeightFromImeInsets", bool, true);
        this.f5321g5 = dVar122;
        f6("AndroidKeyboardHeightFromImeInsets", dVar122);
        com.roblox.client.flags.a.d dVar123 = new com.roblox.client.flags.a.d("AndroidWebViewInsetDrivenOffset", bool, true);
        this.f5329h5 = dVar123;
        f6("AndroidWebViewInsetDrivenOffset", dVar123);
        com.roblox.client.flags.a.d dVar124 = new com.roblox.client.flags.a.d("EnableAndroidPasswordSuggestion2", bool, true);
        this.f5337i5 = dVar124;
        f6("EnableAndroidPasswordSuggestion2", dVar124);
        com.roblox.client.flags.a.d dVar125 = new com.roblox.client.flags.a.d("EnableAutofillEvents", bool, true);
        this.f5345j5 = dVar125;
        f6("EnableAutofillEvents", dVar125);
        com.roblox.client.flags.a.g gVar7 = new com.roblox.client.flags.a.g("DebugNativeAdProcessContextOverride", BuildConfig.FLAVOR, false);
        this.f5353k5 = gVar7;
        f6("DebugNativeAdProcessContextOverride", gVar7);
        com.roblox.client.flags.a.g gVar8 = new com.roblox.client.flags.a.g("DebugRewardedAdProcessContextOverride", BuildConfig.FLAVOR, false);
        this.f5361l5 = gVar8;
        f6("DebugRewardedAdProcessContextOverride", gVar8);
        com.roblox.client.flags.a.f fVar19 = new com.roblox.client.flags.a.f("RewardedAdExperimentVariantMismatchTelemetryHundredthsPercent", 0, false);
        this.f5369m5 = fVar19;
        f6("RewardedAdExperimentVariantMismatchTelemetryHundredthsPercent", fVar19);
        com.roblox.client.flags.a.d dVar126 = new com.roblox.client.flags.a.d("CloseDeeplinkFlowEarlier", bool, false);
        this.f5377n5 = dVar126;
        f6("CloseDeeplinkFlowEarlier", dVar126);
        com.roblox.client.flags.a.d dVar127 = new com.roblox.client.flags.a.d("PassFlagSignatureToEngine", bool, true);
        this.f5385o5 = dVar127;
        f6("PassFlagSignatureToEngine", dVar127);
        com.roblox.client.flags.a.d dVar128 = new com.roblox.client.flags.a.d("EnableChannelsMigrationSecondPhase3", bool, true);
        this.f5393p5 = dVar128;
        f6("EnableChannelsMigrationSecondPhase3", dVar128);
        com.roblox.client.flags.a.d dVar129 = new com.roblox.client.flags.a.d("EnableFriendPresenceNotificationChannel", bool, true);
        this.f5401q5 = dVar129;
        f6("EnableFriendPresenceNotificationChannel", dVar129);
        com.roblox.client.flags.a.d dVar130 = new com.roblox.client.flags.a.d("EnableAndroidCallPushNotification", bool, true);
        this.f5409r5 = dVar130;
        f6("EnableAndroidCallPushNotification", dVar130);
        com.roblox.client.flags.a.d dVar131 = new com.roblox.client.flags.a.d("EnableWarmPushNotificationLaunch", bool, true);
        this.f5417s5 = dVar131;
        f6("EnableWarmPushNotificationLaunch", dVar131);
        com.roblox.client.flags.a.d dVar132 = new com.roblox.client.flags.a.d("EnableVesta", bool, true);
        this.f5425t5 = dVar132;
        f6("EnableVesta", dVar132);
        com.roblox.client.flags.a.d dVar133 = new com.roblox.client.flags.a.d("EnableSamsungIapNewVersionWithObfuscatedProfileId", bool, true);
        this.f5433u5 = dVar133;
        f6("EnableSamsungIapNewVersionWithObfuscatedProfileId", dVar133);
        com.roblox.client.flags.a.d dVar134 = new com.roblox.client.flags.a.d("SkipChannelBurnOnBackgroundStart", bool, true);
        this.f5441v5 = dVar134;
        f6("SkipChannelBurnOnBackgroundStart", dVar134);
        com.roblox.client.flags.a.d dVar135 = new com.roblox.client.flags.a.d("PTFDisablesPersonaSdk", bool, true);
        this.w5 = dVar135;
        f6("PTFDisablesPersonaSdk", dVar135);
        com.roblox.client.flags.a.d dVar136 = new com.roblox.client.flags.a.d("PTFDisableSurfaceViewRequestFocus", bool, true);
        this.x5 = dVar136;
        f6("PTFDisableSurfaceViewRequestFocus", dVar136);
        com.roblox.client.flags.a.d dVar137 = new com.roblox.client.flags.a.d("EnableTextInputRestoreOnShowKeyboard", bool, true);
        this.f5463y5 = dVar137;
        f6("EnableTextInputRestoreOnShowKeyboard", dVar137);
        com.roblox.client.flags.a.d dVar138 = new com.roblox.client.flags.a.d("StratusEnableSetStatusBarVisibility", bool, true);
        this.f5471z5 = dVar138;
        f6("StratusEnableSetStatusBarVisibility", dVar138);
        com.roblox.client.flags.a.d dVar139 = new com.roblox.client.flags.a.d("EnableHideAndroidStatusBarInLandscape", bool, true);
        this.A5 = dVar139;
        f6("EnableHideAndroidStatusBarInLandscape", dVar139);
        com.roblox.client.flags.a.d dVar140 = new com.roblox.client.flags.a.d("EnableAndroidUnifiedSystemBarControl2", bool, false);
        this.B5 = dVar140;
        f6("EnableAndroidUnifiedSystemBarControl2", dVar140);
        com.roblox.client.flags.a.d dVar141 = new com.roblox.client.flags.a.d("RevertNewPasswordInputTypeChange", bool, true);
        this.C5 = dVar141;
        f6("RevertNewPasswordInputTypeChange", dVar141);
        com.roblox.client.flags.a.d dVar142 = new com.roblox.client.flags.a.d("AndroidWebViewFocusFix", bool, true);
        this.D5 = dVar142;
        f6("AndroidWebViewFocusFix", dVar142);
        com.roblox.client.flags.a.d dVar143 = new com.roblox.client.flags.a.d("SkipFlagFetchWorkerAppForeground", bool, true);
        this.E5 = dVar143;
        f6("SkipFlagFetchWorkerAppForeground", dVar143);
        com.roblox.client.flags.a.d dVar144 = new com.roblox.client.flags.a.d("ShowHeaderForRobux", bool, true);
        this.F5 = dVar144;
        f6("ShowHeaderForRobux", dVar144);
        com.roblox.client.flags.a.d dVar145 = new com.roblox.client.flags.a.d("AndroidSendTouchEndVelocity", bool, true);
        this.G5 = dVar145;
        f6("AndroidSendTouchEndVelocity", dVar145);
        com.roblox.client.flags.a.d dVar146 = new com.roblox.client.flags.a.d("AndroidProcessHistoricalTouchEvents", bool, true);
        this.H5 = dVar146;
        f6("AndroidProcessHistoricalTouchEvents", dVar146);
        com.roblox.client.flags.a.d dVar147 = new com.roblox.client.flags.a.d("AndroidGuardNullInputAdapter", bool, true);
        this.I5 = dVar147;
        f6("AndroidGuardNullInputAdapter", dVar147);
        com.roblox.client.flags.a.d dVar148 = new com.roblox.client.flags.a.d("FixHapticProtocolCrash", bool, true);
        this.J5 = dVar148;
        f6("FixHapticProtocolCrash", dVar148);
        com.roblox.client.flags.a.d dVar149 = new com.roblox.client.flags.a.d("EnableInflateTracking", bool, true);
        this.K5 = dVar149;
        f6("EnableInflateTracking", dVar149);
        com.roblox.client.flags.a.d dVar150 = new com.roblox.client.flags.a.d("EnableDeferredLayoutInflation", bool, true);
        this.L5 = dVar150;
        f6("EnableDeferredLayoutInflation", dVar150);
        com.roblox.client.flags.a.d dVar151 = new com.roblox.client.flags.a.d("StratusKeepScreenOn", bool, true);
        this.M5 = dVar151;
        f6("StratusKeepScreenOn", dVar151);
        com.roblox.client.flags.a.d dVar152 = new com.roblox.client.flags.a.d("EnableGameStreamingOrientationChangeAndroid", bool, true);
        this.N5 = dVar152;
        f6("EnableGameStreamingOrientationChangeAndroid", dVar152);
        com.roblox.client.flags.a.d dVar153 = new com.roblox.client.flags.a.d("CrashWhenAppBridgeNotStarted", bool, true);
        this.O5 = dVar153;
        f6("CrashWhenAppBridgeNotStarted", dVar153);
        com.roblox.client.flags.a.d dVar154 = new com.roblox.client.flags.a.d("EnableBackgroundOtaPolling2", bool, true);
        this.P5 = dVar154;
        f6("EnableBackgroundOtaPolling2", dVar154);
        com.roblox.client.flags.a.d dVar155 = new com.roblox.client.flags.a.d("DebugSkipInAppOtaDownload", bool, true);
        this.Q5 = dVar155;
        f6("DebugSkipInAppOtaDownload", dVar155);
        com.roblox.client.flags.a.d dVar156 = new com.roblox.client.flags.a.d("DebugSkipOtaPatchVerification", bool, true);
        this.R5 = dVar156;
        f6("DebugSkipOtaPatchVerification", dVar156);
        com.roblox.client.flags.a.d dVar157 = new com.roblox.client.flags.a.d("EnableOtaWorkerFlagsFromSchedule", bool, false);
        this.S5 = dVar157;
        f6("EnableOtaWorkerFlagsFromSchedule", dVar157);
        com.roblox.client.flags.a.d dVar158 = new com.roblox.client.flags.a.d("EnableOtaWorkerMaxAppVersionCheck", bool, true);
        this.T5 = dVar158;
        f6("EnableOtaWorkerMaxAppVersionCheck", dVar158);
        com.roblox.client.flags.a.d dVar159 = new com.roblox.client.flags.a.d("EnableOtaWorkerRetargetConfigUrl", bool, false);
        this.U5 = dVar159;
        f6("EnableOtaWorkerRetargetConfigUrl", dVar159);
        com.roblox.client.flags.a.d dVar160 = new com.roblox.client.flags.a.d("EnableOtaWorkerBindNetwork", bool, false);
        this.V5 = dVar160;
        f6("EnableOtaWorkerBindNetwork", dVar160);
        com.roblox.client.flags.a.g gVar9 = new com.roblox.client.flags.a.g("DataModelPatcherRevokedPublicKeyIds", BuildConfig.FLAVOR, false);
        this.W5 = gVar9;
        f6("DataModelPatcherRevokedPublicKeyIds", gVar9);
        com.roblox.client.flags.a.g gVar10 = new com.roblox.client.flags.a.g("DataModelPatcherRevokedSignatureTypes", BuildConfig.FLAVOR, false);
        this.X5 = gVar10;
        f6("DataModelPatcherRevokedSignatureTypes", gVar10);
        com.roblox.client.flags.a.f fVar20 = new com.roblox.client.flags.a.f("BackgroundOtaPollingIntervalMinutes", 60, false);
        this.Y5 = fVar20;
        f6("BackgroundOtaPollingIntervalMinutes", fVar20);
        com.roblox.client.flags.a.f fVar21 = new com.roblox.client.flags.a.f("BackgroundOtaPollingFlexMinutes", 30, false);
        this.Z5 = fVar21;
        f6("BackgroundOtaPollingFlexMinutes", fVar21);
        com.roblox.client.flags.a.f fVar22 = new com.roblox.client.flags.a.f("BackgroundOtaPollingMaxRetryAttempts", 3, false);
        this.f5275a6 = fVar22;
        f6("BackgroundOtaPollingMaxRetryAttempts", fVar22);
        com.roblox.client.flags.a.f fVar23 = new com.roblox.client.flags.a.f("BackgroundOtaPollingInactivityDays", 3, false);
        this.f5282b6 = fVar23;
        f6("BackgroundOtaPollingInactivityDays", fVar23);
        com.roblox.client.flags.a.d dVar161 = new com.roblox.client.flags.a.d("BackgroundOtaPollingWifiOnly", bool, true);
        this.f5290c6 = dVar161;
        f6("BackgroundOtaPollingWifiOnly", dVar161);
        com.roblox.client.flags.a.d dVar162 = new com.roblox.client.flags.a.d("EnableDesignFoundations", bool, true);
        this.f5298d6 = dVar162;
        f6("EnableDesignFoundations", dVar162);
        com.roblox.client.flags.a.f fVar24 = new com.roblox.client.flags.a.f("GmaSdkAdapterInitInfoEventThrottleHundredthsPercent", 0, false);
        this.f5306e6 = fVar24;
        f6("GmaSdkAdapterInitInfoEventThrottleHundredthsPercent", fVar24);
        com.roblox.client.flags.a.d dVar163 = new com.roblox.client.flags.a.d("EnableAndroidWebViewMemoryTelemetry", bool, true);
        this.f5314f6 = dVar163;
        f6("EnableAndroidWebViewMemoryTelemetry", dVar163);
        com.roblox.client.flags.a.d dVar164 = new com.roblox.client.flags.a.d("EnableAndroidWebViewLeakFix", bool, true);
        this.f5322g6 = dVar164;
        f6("EnableAndroidWebViewLeakFix", dVar164);
        com.roblox.client.flags.a.d dVar165 = new com.roblox.client.flags.a.d("EnablePayloadDrivenNotificationChannels", bool, true);
        this.f5330h6 = dVar165;
        f6("EnablePayloadDrivenNotificationChannels", dVar165);
        com.roblox.client.flags.a.d dVar166 = new com.roblox.client.flags.a.d("EnableSignalCheckoutSessionIdOnPurchase", bool, true);
        this.f5338i6 = dVar166;
        f6("EnableSignalCheckoutSessionIdOnPurchase", dVar166);
        com.roblox.client.flags.a.d dVar167 = new com.roblox.client.flags.a.d("EnableGameIdToExcludeParameterAndroid", bool, true);
        this.f5346j6 = dVar167;
        f6("EnableGameIdToExcludeParameterAndroid", dVar167);
        com.roblox.client.flags.a.d dVar168 = new com.roblox.client.flags.a.d("EnableGmaSdkInSessionActivation", bool, true);
        this.f5354k6 = dVar168;
        f6("EnableGmaSdkInSessionActivation", dVar168);
        com.roblox.client.flags.a.d dVar169 = new com.roblox.client.flags.a.d("EnableGmaSdkControllerImpl", bool, true);
        this.f5362l6 = dVar169;
        f6("EnableGmaSdkControllerImpl", dVar169);
        com.roblox.client.flags.a.d dVar170 = new com.roblox.client.flags.a.d("EnableGmaSdkEarlyInit", bool, true);
        this.f5370m6 = dVar170;
        f6("EnableGmaSdkEarlyInit", dVar170);
        com.roblox.client.flags.a.d dVar171 = new com.roblox.client.flags.a.d("EnableRewardedAdEntryPointDestroyFix", bool, false);
        this.f5378n6 = dVar171;
        f6("EnableRewardedAdEntryPointDestroyFix", dVar171);
        com.roblox.client.flags.a.f fVar25 = new com.roblox.client.flags.a.f("GmaSdkServeAdTimeoutInSeconds", 10, false);
        this.f5386o6 = fVar25;
        f6("GmaSdkServeAdTimeoutInSeconds", fVar25);
        com.roblox.client.flags.a.d dVar172 = new com.roblox.client.flags.a.d("FixAdNotReadyPlaybackStatus", bool, true);
        this.f5394p6 = dVar172;
        f6("FixAdNotReadyPlaybackStatus", dVar172);
        com.roblox.client.flags.a.f fVar26 = new com.roblox.client.flags.a.f("RewardedVideoGetQueryInfoResultThrottleHundredthsPercent", 0, false);
        this.f5402q6 = fVar26;
        f6("RewardedVideoGetQueryInfoResultThrottleHundredthsPercent", fVar26);
        com.roblox.client.flags.a.d dVar173 = new com.roblox.client.flags.a.d("EnableLazyWorkManagerInit", bool, true);
        this.f5410r6 = dVar173;
        f6("EnableLazyWorkManagerInit", dVar173);
        com.roblox.client.flags.a.d dVar174 = new com.roblox.client.flags.a.d("EnableLibLoadParallelWork", bool, true);
        this.f5418s6 = dVar174;
        f6("EnableLibLoadParallelWork", dVar174);
        com.roblox.client.flags.a.d dVar175 = new com.roblox.client.flags.a.d("EnableOrderedLibRobloxPrefetch", bool, true);
        this.f5426t6 = dVar175;
        f6("EnableOrderedLibRobloxPrefetch", dVar175);
        com.roblox.client.flags.a.d dVar176 = new com.roblox.client.flags.a.d("EnableEarlyAssetUnpack", bool, true);
        this.f5434u6 = dVar176;
        f6("EnableEarlyAssetUnpack", dVar176);
        com.roblox.client.flags.a.d dVar177 = new com.roblox.client.flags.a.d("EnableEarlyPlayIntegrityWarmup", bool, true);
        this.f5442v6 = dVar177;
        f6("EnableEarlyPlayIntegrityWarmup", dVar177);
        com.roblox.client.flags.a.d dVar178 = new com.roblox.client.flags.a.d("EnableEarlySharedPrefsWarmup", bool, true);
        this.f5449w6 = dVar178;
        f6("EnableEarlySharedPrefsWarmup", dVar178);
        com.roblox.client.flags.a.d dVar179 = new com.roblox.client.flags.a.d("EnableClassicLauncherIconTelemetryFixAndroid", bool, true);
        this.f5456x6 = dVar179;
        f6("EnableClassicLauncherIconTelemetryFixAndroid", dVar179);
        com.roblox.client.flags.a.d dVar180 = new com.roblox.client.flags.a.d("EnableSSOOptions3", bool, true);
        this.f5464y6 = dVar180;
        f6("EnableSSOOptions3", dVar180);
        com.roblox.client.flags.a.d dVar181 = new com.roblox.client.flags.a.d("EnableGoogleSSO", bool, false);
        this.f5472z6 = dVar181;
        f6("EnableGoogleSSO", dVar181);
        com.roblox.client.flags.a.d dVar182 = new com.roblox.client.flags.a.d("EnableAppleSSO3", bool, false);
        this.A6 = dVar182;
        f6("EnableAppleSSO3", dVar182);
        com.roblox.client.flags.a.d dVar183 = new com.roblox.client.flags.a.d("EnableEdgeToEdgeMigrationAndroid", bool, true);
        this.B6 = dVar183;
        f6("EnableEdgeToEdgeMigrationAndroid", dVar183);
        com.roblox.client.flags.a.d dVar184 = new com.roblox.client.flags.a.d("EnableIncomingCallBottomInsetAndroid", bool, true);
        this.C6 = dVar184;
        f6("EnableIncomingCallBottomInsetAndroid", dVar184);
        com.roblox.client.flags.a.d dVar185 = new com.roblox.client.flags.a.d("EnableGameActivityVersionBFlagCache", bool, true);
        this.D6 = dVar185;
        f6("EnableGameActivityVersionBFlagCache", dVar185);
        com.roblox.client.flags.a.d dVar186 = new com.roblox.client.flags.a.d("EnableAppEventsAfterLuaAppRestartAndroid", bool, true);
        this.E6 = dVar186;
        f6("EnableAppEventsAfterLuaAppRestartAndroid", dVar186);
        com.roblox.client.flags.a.f fVar27 = new com.roblox.client.flags.a.f("GmasdkBackgroundInstallDelayMs", numValueOf, false);
        this.F6 = fVar27;
        f6("GmasdkBackgroundInstallDelayMs", fVar27);
        com.roblox.client.flags.a.d dVar187 = new com.roblox.client.flags.a.d("GmasdkBackgroundInstallEnabledAndroid", bool, false);
        this.G6 = dVar187;
        f6("GmasdkBackgroundInstallEnabledAndroid", dVar187);
        com.roblox.client.flags.a.d dVar188 = new com.roblox.client.flags.a.d("PioneerExitOnNativeExit", bool, false);
        this.H6 = dVar188;
        f6("PioneerExitOnNativeExit", dVar188);
        com.roblox.client.flags.a.d dVar189 = new com.roblox.client.flags.a.d("AndroidSoftButtonsHeightFromInsets", bool2, false);
        this.I6 = dVar189;
        f6("AndroidSoftButtonsHeightFromInsets", dVar189);
        com.roblox.client.flags.a.d dVar190 = new com.roblox.client.flags.a.d("PioneerPublishIdleLeave", bool, false);
        this.J6 = dVar190;
        f6("PioneerPublishIdleLeave", dVar190);
        com.roblox.client.flags.a.d dVar191 = new com.roblox.client.flags.a.d("DisableAndroidFirebaseAnalyticsConsentGate", bool, true);
        this.K6 = dVar191;
        f6("DisableAndroidFirebaseAnalyticsConsentGate", dVar191);
        com.roblox.client.flags.a.d dVar192 = new com.roblox.client.flags.a.d("DisableAndroidAppsFlyerHonorSavedBlock", bool, true);
        this.L6 = dVar192;
        f6("DisableAndroidAppsFlyerHonorSavedBlock", dVar192);
        com.roblox.client.flags.a.d dVar193 = new com.roblox.client.flags.a.d("EnableAndroidAppsFlyerStartOutcomeTelemetry", bool, true);
        this.M6 = dVar193;
        f6("EnableAndroidAppsFlyerStartOutcomeTelemetry", dVar193);
        com.roblox.client.flags.a.d dVar194 = new com.roblox.client.flags.a.d("EnableAndroidHoldUnflaggedUntilConsent", bool, true);
        this.N6 = dVar194;
        f6("EnableAndroidHoldUnflaggedUntilConsent", dVar194);
        com.roblox.client.flags.a.d dVar195 = new com.roblox.client.flags.a.d("GmaSdkDisableDefaultInitialize", bool, true);
        this.O6 = dVar195;
        f6("GmaSdkDisableDefaultInitialize", dVar195);
        com.roblox.client.flags.a.d dVar196 = new com.roblox.client.flags.a.d("EnablePixelLauncherShortcutIconWorkaround", bool, true);
        this.P6 = dVar196;
        f6("EnablePixelLauncherShortcutIconWorkaround", dVar196);
    }

    @Override // bi.i
    public boolean A() {
        return this.I4.o().booleanValue();
    }

    @Override // bi.i
    public boolean A0() {
        return this.D0.k().booleanValue();
    }

    @Override // bi.i
    public boolean A1() {
        return this.f5463y5.o().booleanValue();
    }

    @Override // bi.i
    public String A2() {
        return this.f5372n0.i();
    }

    @Override // bi.i
    public boolean A3() {
        return this.B0.k().booleanValue();
    }

    @Override // bi.i
    public String A4() {
        return this.f5353k5.i();
    }

    @Override // bi.i
    public boolean A5() {
        return this.O2.o().booleanValue();
    }

    @Override // bi.i
    public boolean B() {
        return this.J0.k().booleanValue();
    }

    @Override // bi.i
    public String B0() {
        return this.f5446w2.i();
    }

    @Override // bi.i
    public boolean B1() {
        return this.f5313f5.o().booleanValue();
    }

    @Override // bi.i
    public boolean B2() {
        return this.f5341j1.k().booleanValue();
    }

    @Override // bi.i
    public boolean B3() {
        return this.H2.o().booleanValue();
    }

    @Override // bi.i
    public boolean B4() {
        return this.f5415s3.o().booleanValue();
    }

    @Override // bi.i
    public boolean B5() {
        return this.f5269a0.k().booleanValue();
    }

    @Override // bi.i
    public boolean C() {
        return this.f5320g4.o().booleanValue();
    }

    @Override // bi.i
    public boolean C0() {
        return this.f5344j4.o().booleanValue();
    }

    @Override // bi.i
    public boolean C1() {
        return this.f5350k2.k().booleanValue();
    }

    @Override // bi.i
    public boolean C2() {
        return this.f5434u6.o().booleanValue();
    }

    @Override // bi.i
    public boolean C3() {
        return this.H6.o().booleanValue();
    }

    @Override // bi.i
    public boolean C4() {
        return this.U3.o().booleanValue();
    }

    @Override // bi.i
    public boolean C5() {
        return this.f5271a2.k().booleanValue();
    }

    @Override // bi.i
    public boolean D() {
        return this.M3.o().booleanValue();
    }

    @Override // bi.i
    public boolean D0() {
        return this.Z3.o().booleanValue();
    }

    @Override // bi.i
    public boolean D1() {
        return this.f5461y3.o().booleanValue();
    }

    @Override // bi.i
    public String D2() {
        return this.f5465z.i();
    }

    @Override // bi.i
    public boolean D3() {
        return this.U5.o().booleanValue();
    }

    @Override // bi.i
    public int D4() {
        return this.Z2.i().intValue();
    }

    @Override // bi.i
    public boolean D5() {
        return this.H0.k().booleanValue();
    }

    @Override // bi.i
    public int E() {
        return this.f5387p.i().intValue();
    }

    @Override // bi.i
    public String E0() {
        return this.f5384o4.i();
    }

    @Override // bi.i
    public boolean E1() {
        return this.f5370m6.o().booleanValue();
    }

    @Override // bi.i
    public boolean E2() {
        return this.f5357l1.k().booleanValue();
    }

    @Override // bi.i
    public boolean E3() {
        return this.f5318g2.k().booleanValue();
    }

    @Override // bi.i
    public long E4() {
        return this.U1.i().longValue();
    }

    @Override // bi.i
    public boolean E5() {
        return this.H4.o().booleanValue();
    }

    @Override // bi.i
    public boolean F() {
        return this.f5452x1.k().booleanValue();
    }

    @Override // bi.i
    public boolean F0() {
        return this.D4.o().booleanValue();
    }

    @Override // bi.i
    public boolean F1() {
        return this.P5.o().booleanValue();
    }

    @Override // bi.i
    public boolean F2() {
        return this.M2.o().booleanValue();
    }

    @Override // bi.i
    public boolean F3() {
        return this.f5346j6.o().booleanValue();
    }

    @Override // bi.i
    public boolean F4() {
        return this.J5.o().booleanValue();
    }

    @Override // bi.i
    public int F5() {
        return this.f5348k0.i().intValue();
    }

    @Override // bi.i
    public boolean G() {
        return this.B6.o().booleanValue();
    }

    @Override // bi.i
    public boolean G0() {
        return this.f5289c5.o().booleanValue();
    }

    @Override // bi.i
    public boolean G1() {
        return this.A2.o().booleanValue();
    }

    @Override // bi.i
    public boolean G2() {
        return this.S4.o().booleanValue();
    }

    @Override // bi.i
    public boolean G3() {
        return this.C4.o().booleanValue();
    }

    @Override // bi.i
    public int G4() {
        return this.E4.i().intValue();
    }

    @Override // bi.i
    public String G5() {
        return this.f5391p3.i();
    }

    @Override // bi.i
    public int H() {
        return this.U0.i().intValue();
    }

    @Override // bi.i
    public boolean H0() {
        return this.N6.o().booleanValue();
    }

    @Override // bi.i
    public int H1() {
        return this.f5389p1.i().intValue();
    }

    @Override // bi.i
    public boolean H2() {
        return this.f5325h1.k().booleanValue();
    }

    @Override // bi.i
    public boolean H3() {
        return this.M5.o().booleanValue();
    }

    @Override // bi.i
    public boolean H4() {
        return this.f5382o2.k().booleanValue();
    }

    @Override // bi.i
    public int H5() {
        return this.f5282b6.i().intValue();
    }

    @Override // bi.i
    public boolean I() {
        return this.E5.o().booleanValue();
    }

    @Override // bi.i
    public boolean I0() {
        return this.F5.o().booleanValue();
    }

    @Override // bi.i
    public boolean I1() {
        return this.f5399q3.o().booleanValue();
    }

    @Override // bi.i
    public int I2() {
        return this.f5419t.i().intValue();
    }

    @Override // bi.i
    public boolean I3() {
        return this.f5329h5.o().booleanValue();
    }

    @Override // bi.i
    public int I4() {
        return this.H3.i().intValue();
    }

    @Override // bi.i
    public long I5() {
        return this.U.i().longValue();
    }

    @Override // bi.i
    public boolean J() {
        return this.f5311f3.o().booleanValue();
    }

    @Override // bi.i
    public boolean J0() {
        return this.f5364m0.k().booleanValue();
    }

    @Override // bi.i
    public boolean J1() {
        return this.f5279b3.o().booleanValue();
    }

    @Override // bi.i
    public boolean J2() {
        return this.W4.o().booleanValue();
    }

    @Override // bi.i
    public long J3() {
        return this.f5340j0.i().longValue();
    }

    @Override // bi.i
    public boolean J4() {
        return this.O6.o().booleanValue();
    }

    @Override // bi.i
    public boolean J5() {
        return this.S1.k().booleanValue();
    }

    @Override // bi.i
    public int K() {
        return this.b.i().intValue();
    }

    @Override // bi.i
    public String K0() {
        return this.f5316g0.i();
    }

    @Override // bi.i
    public boolean K1() {
        return this.S3.o().booleanValue();
    }

    @Override // bi.i
    public boolean K2() {
        return this.T4.o().booleanValue();
    }

    @Override // bi.i
    public long K3() {
        return this.V1.i().longValue();
    }

    @Override // bi.i
    public boolean K4() {
        return this.E0.k().booleanValue();
    }

    @Override // bi.i
    public boolean K5() {
        return this.F2.o().booleanValue();
    }

    @Override // bi.i
    public int L() {
        return this.W1.i().intValue();
    }

    @Override // bi.i
    public boolean L0() {
        return this.f5277b1.k().booleanValue();
    }

    @Override // bi.i
    public boolean L1() {
        return this.f5352k4.o().booleanValue();
    }

    @Override // bi.i
    public int L2() {
        return this.G3.i().intValue();
    }

    @Override // bi.i
    public int L3() {
        return this.M1.i().intValue();
    }

    @Override // bi.i
    public boolean L4() {
        return this.f5317g1.k().booleanValue();
    }

    @Override // bi.i
    public boolean L5() {
        return this.f5423t3.o().booleanValue();
    }

    @Override // bi.i
    public int M() {
        return this.H1.i().intValue();
    }

    @Override // bi.i
    public boolean M0() {
        return this.T2.o().booleanValue();
    }

    @Override // bi.i
    public boolean M1() {
        return this.f5458y0.k().booleanValue();
    }

    @Override // bi.i
    public boolean M2() {
        return this.N3.o().booleanValue();
    }

    @Override // bi.i
    public boolean M3() {
        return this.f5278b2.k().booleanValue();
    }

    @Override // bi.i
    public boolean M4() {
        return this.f5287c3.o().booleanValue();
    }

    @Override // bi.i
    public boolean M5() {
        return this.Q5.o().booleanValue();
    }

    @Override // bi.i
    public boolean N() {
        return this.f5429u1.k().booleanValue();
    }

    @Override // bi.i
    public int N0() {
        return this.C.i().intValue();
    }

    @Override // bi.i
    public boolean N1() {
        return this.B4.o().booleanValue();
    }

    @Override // bi.i
    public String N2() {
        return this.f5435v.i();
    }

    @Override // bi.i
    public boolean N3() {
        return this.f5345j5.o().booleanValue();
    }

    @Override // bi.i
    public int N4() {
        return this.B2.i().intValue();
    }

    @Override // bi.i
    public boolean N5() {
        return this.M0.k().booleanValue();
    }

    @Override // bi.i
    public boolean O() {
        return this.I6.o().booleanValue();
    }

    @Override // bi.i
    public boolean O0() {
        return this.L5.o().booleanValue();
    }

    @Override // bi.i
    public boolean O1() {
        return this.T3.o().booleanValue();
    }

    @Override // bi.i
    public boolean O2() {
        return this.P6.o().booleanValue();
    }

    @Override // bi.i
    public int O3() {
        return this.f5299e.i().intValue();
    }

    @Override // bi.i
    public int O4() {
        return this.f5455x4.i().intValue();
    }

    @Override // bi.i
    public boolean O5() {
        return this.K0.k().booleanValue();
    }

    @Override // bi.i
    public boolean P() {
        return this.f5273a4.o().booleanValue();
    }

    @Override // bi.i
    public boolean P0() {
        return this.M6.o().booleanValue();
    }

    @Override // bi.i
    public boolean P1() {
        return this.G2.o().booleanValue();
    }

    @Override // bi.i
    public boolean P2() {
        return this.f5322g6.o().booleanValue();
    }

    @Override // bi.i
    public boolean P3() {
        return this.f5396q0.k().booleanValue();
    }

    @Override // bi.i
    public String P4() {
        return this.f5445w1.i();
    }

    @Override // bi.i
    public boolean P5() {
        return this.f5336i4.o().booleanValue();
    }

    @Override // bi.i
    public int Q() {
        return this.A.i().intValue();
    }

    @Override // bi.i
    public boolean Q0() {
        return this.F3.o().booleanValue();
    }

    @Override // bi.i
    public int Q1() {
        return this.f5309f1.i().intValue();
    }

    @Override // bi.i
    public boolean Q2() {
        return this.f5413s1.k().booleanValue();
    }

    @Override // bi.i
    public boolean Q3() {
        return this.Z1.k().booleanValue();
    }

    @Override // bi.i
    public String Q4() {
        return this.f5457y.i();
    }

    @Override // bi.i
    public int Q5() {
        return this.f5272a3.i().intValue();
    }

    @Override // bi.i
    public boolean R() {
        return this.N4.o().booleanValue();
    }

    @Override // bi.i
    public String R0() {
        return this.A0.i();
    }

    @Override // bi.i
    public boolean R1() {
        return this.A6.o().booleanValue();
    }

    @Override // bi.i
    public boolean R2() {
        return this.f5412s0.k().booleanValue();
    }

    @Override // bi.i
    public boolean R3() {
        return this.L0.k().booleanValue();
    }

    @Override // bi.i
    public long R4() {
        return this.f5366m2.i().longValue();
    }

    @Override // bi.i
    public boolean R5() {
        return this.B5.o().booleanValue();
    }

    @Override // bi.i
    public boolean S() {
        return this.U2.o().booleanValue();
    }

    @Override // bi.i
    public int S1() {
        return this.f5427u.i().intValue();
    }

    @Override // bi.i
    public boolean S2() {
        return this.f5447w3.o().booleanValue();
    }

    @Override // bi.i
    public int S3() {
        return this.f5291d.i().intValue();
    }

    @Override // bi.i
    public boolean S4() {
        return this.f5388p0.k().booleanValue();
    }

    @Override // bi.i
    public boolean S5() {
        return this.f5470z4.o().booleanValue();
    }

    @Override // bi.i
    public int T() {
        return this.f5293d1.i().intValue();
    }

    @Override // bi.i
    public boolean T0() {
        return this.f5324h0.k().booleanValue();
    }

    @Override // bi.i
    public int T1() {
        return this.f5351k3.i().intValue();
    }

    @Override // bi.i
    public boolean T2() {
        return this.f5381o1.k().booleanValue();
    }

    @Override // bi.i
    public String T3() {
        return this.f5308f0.i();
    }

    @Override // bi.i
    public int T4() {
        return this.f5386o6.i().intValue();
    }

    @Override // bi.i
    public boolean T5() {
        return this.f5374n2.k().booleanValue();
    }

    @Override // bi.i
    public boolean U() {
        return this.f5401q5.o().booleanValue();
    }

    @Override // bi.i
    public boolean U0() {
        return this.f5274a5.o().booleanValue();
    }

    @Override // bi.i
    public boolean U1() {
        return this.O1.k().booleanValue();
    }

    @Override // bi.i
    public boolean U2() {
        return this.f5314f6.o().booleanValue();
    }

    @Override // bi.i
    public boolean U3() {
        return this.f5359l3.o().booleanValue();
    }

    @Override // bi.i
    public boolean U4() {
        return this.A5.o().booleanValue();
    }

    @Override // bi.i
    public boolean U5() {
        return this.f5312f4.o().booleanValue();
    }

    @Override // bi.i
    public boolean V() {
        return this.R3.o().booleanValue();
    }

    @Override // bi.i
    public boolean V0() {
        return this.f5330h6.o().booleanValue();
    }

    @Override // bi.i
    public boolean V1() {
        return this.f5448w4.o().booleanValue();
    }

    @Override // bi.i
    public int V2() {
        return this.f5398q2.i().intValue();
    }

    @Override // bi.i
    public boolean V3() {
        return this.D1.k().booleanValue();
    }

    @Override // bi.i
    public boolean V4() {
        return this.f5428u0.k().booleanValue();
    }

    @Override // bi.i
    public int V5() {
        return this.f5339j.i().intValue();
    }

    @Override // bi.i
    public boolean W() {
        return this.f5467z1.k().booleanValue();
    }

    @Override // bi.i
    public int W0() {
        return this.K1.i().intValue();
    }

    @Override // bi.i
    public boolean W1() {
        return this.N5.o().booleanValue();
    }

    @Override // bi.i
    public boolean W2() {
        return this.f5468z2.o().booleanValue();
    }

    @Override // bi.i
    public boolean W3() {
        return this.f5451x0.k().booleanValue();
    }

    @Override // bi.i
    public boolean W4() {
        return this.f5301e1.k().booleanValue();
    }

    @Override // bi.i
    public boolean W5() {
        return this.V2.o().booleanValue();
    }

    @Override // bi.i
    public boolean X() {
        return this.f5362l6.o().booleanValue();
    }

    @Override // bi.i
    public boolean X0() {
        return this.f5378n6.o().booleanValue();
    }

    @Override // bi.i
    public boolean X1() {
        return this.x5.o().booleanValue();
    }

    @Override // bi.i
    public boolean X2() {
        return this.f5394p6.o().booleanValue();
    }

    @Override // bi.i
    public String X3() {
        return this.f5443w.i();
    }

    @Override // bi.i
    public boolean X4() {
        return this.A4.o().booleanValue();
    }

    @Override // bi.i
    public boolean X5() {
        return this.T0.k().booleanValue();
    }

    @Override // bi.i
    public boolean Y() {
        return this.f5375n3.o().booleanValue();
    }

    @Override // bi.i
    public boolean Y0() {
        return this.I5.o().booleanValue();
    }

    @Override // bi.i
    public boolean Y1() {
        return this.F0.k().booleanValue();
    }

    @Override // bi.i
    public int Y2() {
        return this.f5424t4.i().intValue();
    }

    @Override // bi.i
    public boolean Y3() {
        return this.f5431u3.o().booleanValue();
    }

    @Override // bi.i
    public boolean Y4() {
        return this.f5281b5.o().booleanValue();
    }

    @Override // bi.i
    public boolean Y5() {
        return this.J6.o().booleanValue();
    }

    @Override // bi.i
    public String Z() {
        return this.f5416s4.i();
    }

    @Override // bi.i
    public boolean Z0() {
        return this.f5453x2.o().booleanValue();
    }

    @Override // bi.i
    public boolean Z1() {
        return this.f5380o0.k().booleanValue();
    }

    @Override // bi.i
    public boolean Z2() {
        return this.J4.o().booleanValue();
    }

    @Override // bi.i
    public boolean Z4() {
        return this.f5449w6.o().booleanValue();
    }

    @Override // bi.i
    public int Z5() {
        return this.f5402q6.i().intValue();
    }

    @Override // bi.i
    public int a() {
        return this.f5286c2.i().intValue();
    }

    @Override // bi.i
    public int a0() {
        return this.X0.i().intValue();
    }

    @Override // bi.i
    public boolean a1() {
        return this.f5407r3.o().booleanValue();
    }

    @Override // bi.i
    public String a2() {
        return this.f5307f.i();
    }

    @Override // bi.i
    public boolean a3() {
        return this.X3.o().booleanValue();
    }

    @Override // bi.i
    public boolean a4() {
        return this.f5310f2.k().booleanValue();
    }

    @Override // bi.i
    public boolean a5() {
        return this.Z4.o().booleanValue();
    }

    @Override // bi.i
    public boolean a6() {
        return this.N0.k().booleanValue();
    }

    @Override // bi.i
    public int b() {
        return this.f5356l0.i().intValue();
    }

    @Override // bi.i
    public int b0() {
        return this.F6.i().intValue();
    }

    @Override // bi.i
    public boolean b1() {
        return this.f5383o3.o().booleanValue();
    }

    @Override // bi.i
    public boolean b2() {
        return this.I1.k().booleanValue();
    }

    @Override // bi.i
    public boolean b3() {
        return this.M4.o().booleanValue();
    }

    @Override // bi.i
    public boolean b4() {
        return this.Y3.o().booleanValue();
    }

    @Override // bi.i
    public boolean b5() {
        return this.f5414s2.o().booleanValue();
    }

    @Override // bi.i
    public boolean b6() {
        return this.f5404r0.k().booleanValue();
    }

    @Override // bi.i
    public boolean c() {
        return this.f5420t0.k().booleanValue();
    }

    @Override // bi.i
    public boolean c0() {
        return this.H5.o().booleanValue();
    }

    @Override // bi.i
    public boolean c1() {
        return this.f5390p2.k().booleanValue();
    }

    @Override // bi.i
    public int c2() {
        return this.A3.i().intValue();
    }

    @Override // bi.i
    public boolean c3() {
        return this.A1.k().booleanValue();
    }

    @Override // bi.i
    public int c4() {
        return this.L1.i().intValue();
    }

    @Override // bi.i
    public int c5() {
        return this.C3.i().intValue();
    }

    @Override // bi.i
    public boolean c6() {
        return this.f5385o5.o().booleanValue();
    }

    @Override // bi.i
    public boolean d() {
        return this.f5326h2.k().booleanValue();
    }

    @Override // bi.i
    public boolean d0() {
        return this.Q4.o().booleanValue();
    }

    @Override // bi.i
    public boolean d1() {
        return this.f5343j3.o().booleanValue();
    }

    @Override // bi.i
    public long d2() {
        return this.f5395q.i().longValue();
    }

    @Override // bi.i
    public boolean d3() {
        return this.S0.k().booleanValue();
    }

    @Override // bi.i
    public boolean d4() {
        return this.Y2.o().booleanValue();
    }

    @Override // bi.i
    public int d5() {
        return this.Y5.i().intValue();
    }

    @Override // bi.i
    public boolean d6() {
        return this.S5.o().booleanValue();
    }

    @Override // bi.i
    public boolean e() {
        return this.S2.o().booleanValue();
    }

    @Override // bi.i
    public int e0() {
        return this.Z5.i().intValue();
    }

    @Override // bi.i
    public boolean e1() {
        return this.f5297d5.o().booleanValue();
    }

    @Override // bi.i
    public boolean e2() {
        return this.G1.k().booleanValue();
    }

    @Override // bi.i
    public boolean e3() {
        return this.Y1.k().booleanValue();
    }

    @Override // bi.i
    public boolean e4() {
        return this.f5406r2.o().booleanValue();
    }

    @Override // bi.i
    public boolean e5() {
        return this.f5460y2.o().booleanValue();
    }

    @Override // bi.i
    public boolean e6() {
        return this.D6.o().booleanValue();
    }

    @Override // bi.i
    public boolean f() {
        return this.f5454x3.o().booleanValue();
    }

    @Override // bi.i
    public String f0() {
        return this.K3.i();
    }

    @Override // bi.i
    public boolean f1() {
        return this.w5.o().booleanValue();
    }

    @Override // bi.i
    public boolean f2() {
        return this.N2.o().booleanValue();
    }

    @Override // bi.i
    public boolean f3() {
        return this.B3.o().booleanValue();
    }

    @Override // bi.i
    public boolean f4() {
        return this.Y4.o().booleanValue();
    }

    @Override // bi.i
    public boolean f5() {
        return this.P0.k().booleanValue();
    }

    @Override // bi.i
    public boolean g() {
        return this.f5360l4.o().booleanValue();
    }

    @Override // bi.i
    public boolean g0() {
        return this.W0.k().booleanValue();
    }

    @Override // bi.i
    public boolean g1() {
        return this.f5442v6.o().booleanValue();
    }

    @Override // bi.i
    public boolean g2() {
        return this.P3.o().booleanValue();
    }

    @Override // bi.i
    public boolean g3() {
        return this.f5302e2.k().booleanValue();
    }

    @Override // bi.i
    public boolean g4() {
        return this.f5409r5.o().booleanValue();
    }

    @Override // bi.i
    public int g5() {
        return this.N1.i().intValue();
    }

    @Override // bi.i
    public boolean h() {
        return this.f5331i.k().booleanValue();
    }

    @Override // bi.i
    public boolean h0() {
        return this.V5.o().booleanValue();
    }

    @Override // bi.i
    public boolean h1() {
        return this.Q2.o().booleanValue();
    }

    @Override // bi.i
    public int h2() {
        return this.f5432u4.i().intValue();
    }

    @Override // bi.i
    public int h3() {
        return this.f5397q1.i().intValue();
    }

    @Override // bi.i
    public int h4() {
        return this.f5450x.i().intValue();
    }

    @Override // bi.i
    public boolean h5() {
        return this.O4.o().booleanValue();
    }

    @Override // bi.i
    public boolean i() {
        return this.E.k().booleanValue();
    }

    @Override // bi.i
    public boolean i0() {
        return this.f5319g3.o().booleanValue();
    }

    @Override // bi.i
    public boolean i1() {
        return this.Y0.k().booleanValue();
    }

    @Override // bi.i
    public boolean i2() {
        return this.L6.o().booleanValue();
    }

    @Override // bi.i
    public boolean i3() {
        return this.f5367m3.o().booleanValue();
    }

    @Override // bi.i
    public boolean i4() {
        return this.f5410r6.o().booleanValue();
    }

    @Override // bi.i
    public boolean i5() {
        return this.f5430u2.o().booleanValue();
    }

    @Override // bi.i
    public boolean j() {
        return this.T5.o().booleanValue();
    }

    @Override // bi.i
    public boolean j0() {
        return this.f5354k6.o().booleanValue();
    }

    @Override // bi.i
    public boolean j1() {
        return this.f5327h3.o().booleanValue();
    }

    @Override // bi.i
    public boolean j2() {
        return this.E1.k().booleanValue();
    }

    @Override // bi.i
    public boolean j3() {
        return this.X4.o().booleanValue();
    }

    @Override // bi.i
    public boolean j4() {
        return this.U4.o().booleanValue();
    }

    @Override // bi.i
    public boolean j5() {
        return this.C5.o().booleanValue();
    }

    @Override // bi.i
    public boolean k() {
        return this.B1.k().booleanValue();
    }

    @Override // bi.i
    public boolean k0() {
        return this.J2.o().booleanValue();
    }

    @Override // bi.i
    public boolean k1() {
        return this.f5436v0.k().booleanValue();
    }

    @Override // bi.i
    public boolean k2() {
        return this.f5373n1.k().booleanValue();
    }

    @Override // bi.i
    public int k3() {
        return this.f5376n4.i().intValue();
    }

    @Override // bi.i
    public boolean k4() {
        return this.C2.o().booleanValue();
    }

    @Override // bi.i
    public boolean k5() {
        return this.f5471z5.o().booleanValue();
    }

    @Override // bi.i
    public boolean l() {
        return this.f5440v4.o().booleanValue();
    }

    @Override // bi.i
    public boolean l0() {
        return this.K2.o().booleanValue();
    }

    @Override // bi.i
    public boolean l1() {
        return this.Q3.o().booleanValue();
    }

    @Override // bi.i
    public boolean l2() {
        return this.f5462y4.o().booleanValue();
    }

    @Override // bi.i
    public boolean l3() {
        return this.f5288c4.o().booleanValue();
    }

    @Override // bi.i
    public boolean l4() {
        return this.Z0.k().booleanValue();
    }

    @Override // bi.i
    public boolean l5() {
        return this.P2.o().booleanValue();
    }

    @Override // bi.i
    public String m() {
        return this.f5361l5.i();
    }

    @Override // bi.i
    public boolean m0() {
        return this.f5358l2.k().booleanValue();
    }

    @Override // bi.i
    public int m1() {
        return this.f5405r1.i().intValue();
    }

    @Override // bi.i
    public boolean m2() {
        return this.f5438v2.o().booleanValue();
    }

    @Override // bi.i
    public boolean m3() {
        return this.V3.o().booleanValue();
    }

    @Override // bi.i
    public boolean m4() {
        return this.I0.k().booleanValue();
    }

    @Override // bi.i
    public boolean m5() {
        return this.f5469z3.o().booleanValue();
    }

    @Override // bi.i
    public long n() {
        return this.F.i().longValue();
    }

    @Override // bi.i
    public boolean n0() {
        return this.f5323h.k().booleanValue();
    }

    @Override // bi.i
    public int n1() {
        return this.f5349k1.i().intValue();
    }

    @Override // bi.i
    public boolean n2() {
        return this.E6.o().booleanValue();
    }

    @Override // bi.i
    public boolean n3() {
        return this.F1.k().booleanValue();
    }

    @Override // bi.i
    public boolean n4() {
        return this.G0.k().booleanValue();
    }

    @Override // bi.i
    public boolean n5() {
        return this.D3.o().booleanValue();
    }

    @Override // bi.i
    public int o() {
        return this.f5355l.i().intValue();
    }

    @Override // bi.i
    public int o0() {
        return this.J3.i().intValue();
    }

    @Override // bi.i
    public boolean o1() {
        return this.f5464y6.o().booleanValue();
    }

    @Override // bi.i
    public boolean o2() {
        return this.D5.o().booleanValue();
    }

    @Override // bi.i
    public boolean o3() {
        return this.K6.o().booleanValue();
    }

    @Override // bi.i
    public int o4() {
        return this.f5280b4.i().intValue();
    }

    @Override // bi.i
    public boolean o5() {
        return this.O3.o().booleanValue();
    }

    @Override // bi.i
    public String p() {
        return this.f5392p4.i();
    }

    @Override // bi.i
    public boolean p0() {
        return this.f5342j2.k().booleanValue();
    }

    @Override // bi.i
    public boolean p1() {
        return this.I2.o().booleanValue();
    }

    @Override // bi.i
    public boolean p2() {
        return this.G4.o().booleanValue();
    }

    @Override // bi.i
    public boolean p3() {
        return this.K4.o().booleanValue();
    }

    @Override // bi.i
    public int p4() {
        return this.f5363m.i().intValue();
    }

    @Override // bi.i
    public boolean p5() {
        return this.f5466z0.k().booleanValue();
    }

    @Override // bi.i
    public boolean q() {
        return this.R1.k().booleanValue();
    }

    @Override // bi.i
    public boolean q0() {
        return this.P4.o().booleanValue();
    }

    @Override // bi.i
    public int q1() {
        return this.f5275a6.i().intValue();
    }

    @Override // bi.i
    public boolean q2() {
        return this.K5.o().booleanValue();
    }

    @Override // bi.i
    public boolean q3() {
        return this.f5459y1.k().booleanValue();
    }

    @Override // bi.i
    public boolean q4() {
        return this.f5441v5.o().booleanValue();
    }

    @Override // bi.i
    public int q5() {
        return this.f5304e4.i().intValue();
    }

    @Override // bi.i
    public boolean r() {
        return this.R4.o().booleanValue();
    }

    @Override // bi.i
    public boolean r0() {
        return this.f5332i0.k().booleanValue();
    }

    @Override // bi.i
    public boolean r1() {
        return this.G6.o().booleanValue();
    }

    @Override // bi.i
    public String r2() {
        return this.f5365m1.i();
    }

    @Override // bi.i
    public int r3() {
        return this.f5371n.i().intValue();
    }

    @Override // bi.i
    public boolean r4() {
        return this.f5377n5.o().booleanValue();
    }

    @Override // bi.i
    public boolean r5() {
        return this.f5285c1.k().booleanValue();
    }

    @Override // bi.i
    public boolean s() {
        return this.f5421t1.k().booleanValue();
    }

    @Override // bi.i
    public int s0() {
        return this.f5369m5.i().intValue();
    }

    @Override // bi.i
    public int s1() {
        return this.f5403r.i().intValue();
    }

    @Override // bi.i
    public boolean s2() {
        return this.f5408r4.o().booleanValue();
    }

    @Override // bi.i
    public boolean s3() {
        return this.Q1.k().booleanValue();
    }

    @Override // bi.i
    public boolean s4() {
        return this.P1.k().booleanValue();
    }

    @Override // bi.i
    public boolean s5() {
        return this.f5422t2.o().booleanValue();
    }

    @Override // bi.i
    public int t() {
        return this.f5347k.i().intValue();
    }

    @Override // bi.i
    public int t0() {
        return this.f5379o.i().intValue();
    }

    @Override // bi.i
    public boolean t1() {
        return this.Q0.k().booleanValue();
    }

    @Override // bi.i
    public boolean t2() {
        return this.W2.o().booleanValue();
    }

    @Override // bi.i
    public String t3() {
        return this.f5283c.i();
    }

    @Override // bi.i
    public boolean t4() {
        return this.f5418s6.o().booleanValue();
    }

    @Override // bi.i
    public boolean t5() {
        return this.f5305e5.o().booleanValue();
    }

    @Override // bi.i
    public int u() {
        return this.f5411s.i().intValue();
    }

    @Override // bi.i
    public boolean u0() {
        return this.f5270a1.k().booleanValue();
    }

    @Override // bi.i
    public long u1() {
        return this.V0.i().longValue();
    }

    @Override // bi.i
    public boolean u2() {
        return this.f5335i3.o().booleanValue();
    }

    @Override // bi.i
    public boolean u3() {
        return this.O5.o().booleanValue();
    }

    @Override // bi.i
    public boolean u4() {
        return this.f5290c6.o().booleanValue();
    }

    @Override // bi.i
    public boolean u5() {
        return this.G5.o().booleanValue();
    }

    @Override // bi.i
    public int v() {
        return this.f5333i1.i().intValue();
    }

    @Override // bi.i
    public boolean v0() {
        return this.f5393p5.o().booleanValue();
    }

    @Override // bi.i
    public boolean v1() {
        return this.f5338i6.o().booleanValue();
    }

    @Override // bi.i
    public boolean v2() {
        return this.X1.k().booleanValue();
    }

    @Override // bi.i
    public boolean v3() {
        return this.L3.o().booleanValue();
    }

    @Override // bi.i
    public boolean v4() {
        return this.E2.o().booleanValue();
    }

    @Override // bi.i
    public boolean v5() {
        return this.f5400q4.o().booleanValue();
    }

    @Override // bi.i
    public String w() {
        return this.J1.i();
    }

    @Override // bi.i
    public boolean w0() {
        return this.X2.o().booleanValue();
    }

    @Override // bi.i
    public boolean w1() {
        return this.L2.o().booleanValue();
    }

    @Override // bi.i
    public boolean w2() {
        return this.f5328h4.o().booleanValue();
    }

    @Override // bi.i
    public boolean w3() {
        return this.f5437v1.k().booleanValue();
    }

    @Override // bi.i
    public long w4() {
        return this.T1.i().longValue();
    }

    @Override // bi.i
    public int w5() {
        return this.f5306e6.i().intValue();
    }

    @Override // bi.i
    public boolean x() {
        return this.R2.o().booleanValue();
    }

    @Override // bi.i
    public boolean x0() {
        return this.C6.o().booleanValue();
    }

    @Override // bi.i
    public boolean x1() {
        return this.f5303e3.o().booleanValue();
    }

    @Override // bi.i
    public boolean x2() {
        return this.f5417s5.o().booleanValue();
    }

    @Override // bi.i
    public boolean x3() {
        return this.f5368m4.o().booleanValue();
    }

    @Override // bi.i
    public int x4() {
        return this.B.i().intValue();
    }

    @Override // bi.i
    public boolean x5() {
        return this.f5472z6.o().booleanValue();
    }

    @Override // bi.i
    public boolean y() {
        return this.f5439v3.o().booleanValue();
    }

    @Override // bi.i
    public boolean y0() {
        return this.f5456x6.o().booleanValue();
    }

    @Override // bi.i
    public boolean y1() {
        return this.O0.k().booleanValue();
    }

    @Override // bi.i
    public boolean y2() {
        return this.C1.k().booleanValue();
    }

    @Override // bi.i
    public boolean y3() {
        return this.C0.k().booleanValue();
    }

    @Override // bi.i
    public int y4() {
        return this.I3.i().intValue();
    }

    @Override // bi.i
    public boolean y5() {
        return this.f5295d3.o().booleanValue();
    }

    @Override // bi.i
    public boolean z() {
        return this.L4.o().booleanValue();
    }

    @Override // bi.i
    public boolean z0() {
        return this.f5337i5.o().booleanValue();
    }

    @Override // bi.i
    public int z1() {
        return this.F4.i().intValue();
    }

    @Override // bi.i
    public boolean z2() {
        return this.R0.k().booleanValue();
    }

    @Override // bi.i
    public boolean z3() {
        return this.f5334i2.k().booleanValue();
    }

    @Override // bi.i
    public boolean z4() {
        return this.D2.o().booleanValue();
    }

    @Override // bi.i
    public boolean z5() {
        return this.f5321g5.o().booleanValue();
    }
}
