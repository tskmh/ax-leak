package y4;

import androidx.core.view.inputmethod.EditorInfoCompat;
import av.CoroutineName;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Pair;
import p001kotlin.Unit;
import p001kotlin.collections.q0;
import p001kotlin.jvm.functions.Function0;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.DefaultConstructorMarker;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 !2\u00020\u0001:\u00018Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J9\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000bH\u0000¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020$0*2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b0\u0010\u001dJ/\u00104\u001a\u00020\u000f2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f01H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u00060Nj\u0002`O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010PR(\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000b018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Ly4/l0;", BuildConfig.FLAVOR, "Ly4/u;", "database", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "shadowTablesMap", BuildConfig.FLAVOR, "viewTables", BuildConfig.FLAVOR, "tableNames", BuildConfig.FLAVOR, "useTempTable", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "onInvalidatedTablesIds", "<init>", "(Ly4/u;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "names", "t", "([Ljava/lang/String;)[Ljava/lang/String;", "Ly4/m;", "connection", "tableId", "v", "(Ly4/m;ILeu/b;)Ljava/lang/Object;", "w", "n", "(Leu/b;)Ljava/lang/Object;", "j", "(Ly4/m;Leu/b;)Ljava/lang/Object;", "Lg5/b;", "l", "(Lg5/b;)V", "resolvedTableNames", BuildConfig.FLAVOR, "tableIds", "emitInitialState", "Ldv/h;", "m", "([Ljava/lang/String;[IZ)Ldv/h;", "Lkotlin/Pair;", "y", "([Ljava/lang/String;)Lkotlin/Pair;", "p", "([I)Z", "q", "x", "Lkotlin/Function0;", "onRefreshScheduled", "onRefreshCompleted", "r", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "s", "()V", "a", "Ly4/u;", "b", "Ljava/util/Map;", "c", "d", "Z", "e", "Lkotlin/jvm/functions/Function1;", "f", "tableIdLookup", "g", "[Ljava/lang/String;", "tablesNames", "Ly4/k;", "h", "Ly4/k;", "observedTableStates", "Ly4/l;", "i", "Ly4/l;", "observedTableVersions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "k", "Lkotlin/jvm/functions/Function0;", "getOnAllowRefresh$room_runtime", "()Lkotlin/jvm/functions/Function0;", "u", "(Lkotlin/jvm/functions/Function0;)V", "onAllowRefresh", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String[] f37343m = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final u database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Map<String, Set<String>> viewTables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final boolean useTempTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Function1<Set<Integer>, Unit> onInvalidatedTablesIds;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Map<String, Integer> tableIdLookup;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String[] tablesNames;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final k observedTableStates;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final l observedTableVersions;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AtomicBoolean pendingRefresh;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public Function0<Boolean> onAllowRefresh;

    /* JADX INFO: renamed from: y4.l0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Ly4/l0$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "Ljava/lang/String;", "TABLE_ID_COLUMN_NAME", "INVALIDATED_COLUMN_NAME", "CREATE_TRACKING_TABLE_SQL", "DROP_TRACKING_TABLE_SQL", "SELECT_UPDATED_TABLES_SQL", "RESET_UPDATED_TABLES_SQL", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String b(String tableName, String triggerType) {
            return "room_table_modification_trigger_" + tableName + '_' + triggerType;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {445, 453}, m = "checkInvalidatedTables")
    public static final class b extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f37354t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f37355u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f37357w;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37355u = obj;
            this.f37357w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return l0.this.j(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ldv/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", l = {239, 239, 243}, m = "invokeSuspend")
    public static final class c extends gu.m implements Function2<dv.i<? super Set<? extends String>>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f37358t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f37359u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ int[] f37361w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f37362x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ String[] f37363y;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", l = {239}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f37364t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ l0 f37365u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(l0 l0Var, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f37365u = l0Var;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new a(this.f37365u, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f37364t;
                if (i10 == 0) {
                    zt.o.b(obj);
                    l0 l0Var = this.f37365u;
                    this.f37364t = 1;
                    if (l0Var.x(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                }
                return Unit.f21539a;
            }
        }

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b<T> implements dv.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p001kotlin.jvm.internal.c0<int[]> f37366a;
            public final /* synthetic */ boolean b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ dv.i<Set<String>> f37367c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String[] f37368d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int[] f37369e;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", f = "InvalidationTracker.kt", l = {247, 256}, m = "emit")
            public static final class a extends gu.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public Object f37370t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public /* synthetic */ Object f37371u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                public final /* synthetic */ b<T> f37372v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                public int f37373w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(b<? super T> bVar, eu.b<? super a> bVar2) {
                    super(bVar2);
                    this.f37372v = bVar;
                }

                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    this.f37371u = obj;
                    this.f37373w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                    return this.f37372v.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(p001kotlin.jvm.internal.c0<int[]> c0Var, boolean z10, dv.i<? super Set<String>> iVar, String[] strArr, int[] iArr) {
                this.f37366a = c0Var;
                this.b = z10;
                this.f37367c = iVar;
                this.f37368d = strArr;
                this.f37369e = iArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
            
                return r1;
             */
            @Override // dv.i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(int[] r13, eu.b<? super p001kotlin.Unit> r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof y4.l0.c.b.a
                    if (r0 == 0) goto L13
                    r0 = r14
                    y4.l0$c$b$a r0 = (y4.l0.c.b.a) r0
                    int r1 = r0.f37373w
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f37373w = r1
                    goto L18
                L13:
                    y4.l0$c$b$a r0 = new y4.l0$c$b$a
                    r0.<init>(r12, r14)
                L18:
                    java.lang.Object r14 = r0.f37371u
                    java.lang.Object r1 = fu.c.e()
                    int r2 = r0.f37373w
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L39
                    if (r2 == r4) goto L31
                    if (r2 != r3) goto L29
                    goto L31
                L29:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L31:
                    java.lang.Object r13 = r0.f37370t
                    int[] r13 = (int[]) r13
                    zt.o.b(r14)
                    goto L9f
                L39:
                    zt.o.b(r14)
                    kotlin.jvm.internal.c0<int[]> r14 = r12.f37366a
                    T r2 = r14.f21608a
                    if (r2 != 0) goto L59
                    boolean r14 = r12.b
                    if (r14 == 0) goto L9f
                    dv.i<java.util.Set<java.lang.String>> r14 = r12.f37367c
                    java.lang.String[] r2 = r12.f37368d
                    java.util.Set r2 = p001kotlin.collections.m.m0(r2)
                    r0.f37370t = r13
                    r0.f37373w = r4
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto L9f
                    goto L9e
                L59:
                    java.lang.String[] r2 = r12.f37368d
                    int[] r4 = r12.f37369e
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    int r6 = r2.length
                    r7 = 0
                    r8 = r7
                L65:
                    if (r7 >= r6) goto L88
                    r9 = r2[r7]
                    int r10 = r8 + 1
                    T r11 = r14.f21608a
                    if (r11 == 0) goto L80
                    int[] r11 = (int[]) r11
                    r8 = r4[r8]
                    r11 = r11[r8]
                    r8 = r13[r8]
                    if (r11 == r8) goto L7c
                    r5.add(r9)
                L7c:
                    int r7 = r7 + 1
                    r8 = r10
                    goto L65
                L80:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "Required value was null."
                    r13.<init>(r14)
                    throw r13
                L88:
                    boolean r14 = r5.isEmpty()
                    if (r14 != 0) goto L9f
                    dv.i<java.util.Set<java.lang.String>> r14 = r12.f37367c
                    java.util.Set r2 = p001kotlin.collections.CollectionsKt.Q0(r5)
                    r0.f37370t = r13
                    r0.f37373w = r3
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto L9f
                L9e:
                    return r1
                L9f:
                    kotlin.jvm.internal.c0<int[]> r14 = r12.f37366a
                    r14.f21608a = r13
                    kotlin.Unit r13 = p001kotlin.Unit.f21539a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: y4.l0.c.b.emit(int[], eu.b):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int[] iArr, boolean z10, String[] strArr, eu.b<? super c> bVar) {
            super(2, bVar);
            this.f37361w = iArr;
            this.f37362x = z10;
            this.f37363y = strArr;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            c cVar = l0.this.new c(this.f37361w, this.f37362x, this.f37363y, bVar);
            cVar.f37359u = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        
            if (av.i.g((p001kotlin.coroutines.CoroutineContext) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        
            if (r12.a(r4, r11) == r0) goto L28;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r11.f37358t
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1a
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1a:
                zt.o.b(r12)     // Catch: java.lang.Throwable -> L1f
                goto L95
            L1f:
                r0 = move-exception
                r12 = r0
                goto L9b
            L23:
                java.lang.Object r1 = r11.f37359u
                dv.i r1 = (dv.i) r1
                zt.o.b(r12)
                goto L71
            L2b:
                java.lang.Object r1 = r11.f37359u
                dv.i r1 = (dv.i) r1
                zt.o.b(r12)
                goto L5d
            L33:
                zt.o.b(r12)
                java.lang.Object r12 = r11.f37359u
                dv.i r12 = (dv.i) r12
                y4.l0 r1 = y4.l0.this
                y4.k r1 = y4.l0.e(r1)
                int[] r6 = r11.f37361w
                boolean r1 = r1.i(r6)
                if (r1 == 0) goto L73
                y4.l0 r1 = y4.l0.this
                y4.u r1 = y4.l0.d(r1)
                r11.f37359u = r12
                r11.f37358t = r5
                r5 = 0
                java.lang.Object r1 = d5.a.b(r1, r5, r11)
                if (r1 != r0) goto L5a
                goto L94
            L5a:
                r10 = r1
                r1 = r12
                r12 = r10
            L5d:
                kotlin.coroutines.CoroutineContext r12 = (p001kotlin.coroutines.CoroutineContext) r12
                y4.l0$c$a r5 = new y4.l0$c$a
                y4.l0 r6 = y4.l0.this
                r5.<init>(r6, r2)
                r11.f37359u = r1
                r11.f37358t = r4
                java.lang.Object r12 = av.i.g(r12, r5, r11)
                if (r12 != r0) goto L71
                goto L94
            L71:
                r7 = r1
                goto L74
            L73:
                r7 = r12
            L74:
                kotlin.jvm.internal.c0 r5 = new kotlin.jvm.internal.c0     // Catch: java.lang.Throwable -> L1f
                r5.<init>()     // Catch: java.lang.Throwable -> L1f
                y4.l0 r12 = y4.l0.this     // Catch: java.lang.Throwable -> L1f
                y4.l r12 = y4.l0.f(r12)     // Catch: java.lang.Throwable -> L1f
                y4.l0$c$b r4 = new y4.l0$c$b     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r11.f37362x     // Catch: java.lang.Throwable -> L1f
                java.lang.String[] r8 = r11.f37363y     // Catch: java.lang.Throwable -> L1f
                int[] r9 = r11.f37361w     // Catch: java.lang.Throwable -> L1f
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1f
                r11.f37359u = r2     // Catch: java.lang.Throwable -> L1f
                r11.f37358t = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r12 = r12.a(r4, r11)     // Catch: java.lang.Throwable -> L1f
                if (r12 != r0) goto L95
            L94:
                return r0
            L95:
                zt.d r12 = new zt.d     // Catch: java.lang.Throwable -> L1f
                r12.<init>()     // Catch: java.lang.Throwable -> L1f
                throw r12     // Catch: java.lang.Throwable -> L1f
            L9b:
                y4.l0 r0 = y4.l0.this
                y4.k r0 = y4.l0.e(r0)
                int[] r1 = r11.f37361w
                r0.j(r1)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: y4.l0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dv.i<? super Set<String>> iVar, eu.b<? super Unit> bVar) {
            return ((c) create(iVar, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {417}, m = "notifyInvalidation")
    public static final class d extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f37374t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f37375u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f37377w;

        public d(eu.b<? super d> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37375u = obj;
            this.f37377w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return l0.this.n(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ly4/g0;", "connection", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ly4/g0;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", l = {418, 425}, m = "invokeSuspend")
    public static final class e extends gu.m implements Function2<g0, eu.b<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f37378t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f37379u;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly4/f0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ly4/f0;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", l = {426}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<f0<Set<? extends Integer>>, eu.b<? super Set<? extends Integer>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f37381t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f37382u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ l0 f37383v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(l0 l0Var, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f37383v = l0Var;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                a aVar = new a(this.f37383v, bVar);
                aVar.f37382u = obj;
                return aVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f37381t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                    return obj;
                }
                zt.o.b(obj);
                f0 f0Var = (f0) this.f37382u;
                l0 l0Var = this.f37383v;
                this.f37381t = 1;
                Object objJ = l0Var.j(f0Var, this);
                return objJ == objE ? objE : objJ;
            }

            @Override // p001kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0<Set<Integer>> f0Var, eu.b<? super Set<Integer>> bVar) {
                return ((a) create(f0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        public e(eu.b<? super e> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            e eVar = l0.this.new e(bVar);
            eVar.f37379u = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r7 == r0) goto L20;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r6.f37378t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                zt.o.b(r7)     // Catch: android.database.SQLException -> L5a
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f37379u
                y4.g0 r1 = (y4.g0) r1
                zt.o.b(r7)
                goto L35
            L22:
                zt.o.b(r7)
                java.lang.Object r7 = r6.f37379u
                r1 = r7
                y4.g0 r1 = (y4.g0) r1
                r6.f37379u = r1
                r6.f37378t = r3
                java.lang.Object r7 = r1.b(r6)
                if (r7 != r0) goto L35
                goto L56
            L35:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L42
                java.util.Set r7 = p001kotlin.collections.q0.d()
                return r7
            L42:
                y4.g0$a r7 = y4.g0.a.IMMEDIATE     // Catch: android.database.SQLException -> L5a
                y4.l0$e$a r3 = new y4.l0$e$a     // Catch: android.database.SQLException -> L5a
                y4.l0 r4 = y4.l0.this     // Catch: android.database.SQLException -> L5a
                r5 = 0
                r3.<init>(r4, r5)     // Catch: android.database.SQLException -> L5a
                r6.f37379u = r5     // Catch: android.database.SQLException -> L5a
                r6.f37378t = r2     // Catch: android.database.SQLException -> L5a
                java.lang.Object r7 = r1.c(r7, r3, r6)     // Catch: android.database.SQLException -> L5a
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.util.Set r7 = (java.util.Set) r7     // Catch: android.database.SQLException -> L5a
                return r7
            L5a:
                java.util.Set r7 = p001kotlin.collections.q0.d()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: y4.l0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(g0 g0Var, eu.b<? super Set<Integer>> bVar) {
            return ((e) create(g0Var, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", f = "InvalidationTracker.kt", l = {394}, m = "invokeSuspend")
    public static final class f extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f37384t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f37386v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, eu.b<? super f> bVar) {
            super(2, bVar);
            this.f37386v = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return l0.this.new f(this.f37386v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f37384t;
            try {
                if (i10 == 0) {
                    zt.o.b(obj);
                    l0 l0Var = l0.this;
                    this.f37384t = 1;
                    obj = l0Var.n(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                }
                this.f37386v.invoke();
                return Unit.f21539a;
            } catch (Throwable th2) {
                this.f37386v.invoke();
                throw th2;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {328, 333}, m = "startTrackingTable")
    public static final class g extends gu.d {
        public int B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f37387t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f37388u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f37389v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f37390w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f37391x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f37392y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public /* synthetic */ Object f37393z;

        public g(eu.b<? super g> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37393z = obj;
            this.B |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return l0.this.v(null, 0, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {347}, m = "stopTrackingTable")
    public static final class h extends gu.d {
        public int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f37394t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f37395u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f37396v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f37397w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f37398x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f37399y;

        public h(eu.b<? super h> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37399y = obj;
            this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return l0.this.w(null, 0, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {306}, m = "syncTriggers$room_runtime")
    public static final class i extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f37401t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f37402u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f37404w;

        public i(eu.b<? super i> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37402u = obj;
            this.f37404w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return l0.this.x(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly4/g0;", "connection", BuildConfig.FLAVOR, "<anonymous>", "(Ly4/g0;)V"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {307, 314}, m = "invokeSuspend")
    public static final class j extends gu.m implements Function2<g0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f37405t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f37406u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f37407v;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ly4/f0;", BuildConfig.FLAVOR, "<anonymous>", "(Ly4/f0;)V"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", f = "InvalidationTracker.kt", l = {318, 319}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<f0<Unit>, eu.b<? super Unit>, Object> {
            public final /* synthetic */ k.a[] A;
            public final /* synthetic */ l0 B;
            public final /* synthetic */ g0 C;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f37409t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public Object f37410u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public Object f37411v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public int f37412w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f37413x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public int f37414y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public int f37415z;

            /* JADX INFO: renamed from: y4.l0$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final /* synthetic */ class C0766a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f37416a;

                static {
                    int[] iArr = new int[k.a.values().length];
                    try {
                        iArr[k.a.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[k.a.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[k.a.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f37416a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(k.a[] aVarArr, l0 l0Var, g0 g0Var, eu.b<? super a> bVar) {
                super(2, bVar);
                this.A = aVarArr;
                this.B = l0Var;
                this.C = g0Var;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new a(this.A, this.B, this.C, bVar);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003e  */
            /* JADX WARN: Code duplicated, block: B:26:0x0086  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:27:0x0087). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // gu.a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = fu.c.e()
                    int r1 = r11.f37415z
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.f37414y
                    int r4 = r11.f37413x
                    int r5 = r11.f37412w
                    java.lang.Object r6 = r11.f37411v
                    y4.g0 r6 = (y4.g0) r6
                    java.lang.Object r7 = r11.f37410u
                    y4.l0 r7 = (y4.l0) r7
                    java.lang.Object r8 = r11.f37409t
                    y4.k$a[] r8 = (y4.k.a[]) r8
                    zt.o.b(r12)
                    goto L68
                L24:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L2c:
                    zt.o.b(r12)
                    y4.k$a[] r12 = r11.A
                    y4.l0 r1 = r11.B
                    y4.g0 r4 = r11.C
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3c:
                    if (r4 >= r1) goto L89
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = y4.l0.j.a.C0766a.f37416a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L86
                    if (r5 == r2) goto L71
                    r10 = 3
                    if (r5 != r10) goto L6b
                    r11.f37409t = r8
                    r11.f37410u = r7
                    r11.f37411v = r12
                    r11.f37412w = r9
                    r11.f37413x = r4
                    r11.f37414y = r1
                    r11.f37415z = r2
                    java.lang.Object r5 = y4.l0.i(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                    goto L85
                L66:
                    r6 = r12
                    r5 = r9
                L68:
                    r12 = r6
                    r6 = r5
                    goto L87
                L6b:
                    zt.l r12 = new zt.l
                    r12.<init>()
                    throw r12
                L71:
                    r11.f37409t = r8
                    r11.f37410u = r7
                    r11.f37411v = r12
                    r11.f37412w = r9
                    r11.f37413x = r4
                    r11.f37414y = r1
                    r11.f37415z = r3
                    java.lang.Object r5 = y4.l0.h(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                L85:
                    return r0
                L86:
                    r6 = r9
                L87:
                    int r4 = r4 + r3
                    goto L3c
                L89:
                    kotlin.Unit r12 = p001kotlin.Unit.f21539a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: y4.l0.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // p001kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0<Unit> f0Var, eu.b<? super Unit> bVar) {
                return ((a) create(f0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        public j(eu.b<? super j> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            j jVar = l0.this.new j(bVar);
            jVar.f37407v = obj;
            return jVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0073  */
        @Override // gu.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            g0 g0Var;
            Object objB;
            k kVar;
            ReentrantLock reentrantLock;
            k.a[] aVarArr;
            k.a aVar;
            k kVar2;
            ReentrantLock reentrantLock2;
            Object objE = fu.c.e();
            int i10 = this.f37406u;
            boolean z10 = true;
            if (i10 == 0) {
                zt.o.b(obj);
                g0Var = (g0) this.f37407v;
                this.f37407v = g0Var;
                this.f37406u = 1;
                objB = g0Var.b(this);
                if (objB != objE) {
                }
                return objE;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                reentrantLock2 = (ReentrantLock) this.f37405t;
                kVar2 = (k) this.f37407v;
                try {
                    zt.o.b(obj);
                    reentrantLock = reentrantLock2;
                    kVar = kVar2;
                    kVar.inProgressSync = false;
                    Unit unit = Unit.f21539a;
                    reentrantLock.unlock();
                    return Unit.f21539a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        kVar2.inProgressSync = false;
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        reentrantLock = reentrantLock2;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            }
            g0Var = (g0) this.f37407v;
            zt.o.b(obj);
            objB = obj;
            if (((Boolean) objB).booleanValue()) {
                return Unit.f21539a;
            }
            kVar = l0.this.observedTableStates;
            l0 l0Var = l0.this;
            reentrantLock = kVar.onSyncLock;
            reentrantLock.lock();
            try {
                kVar.inProgressSync = true;
                ReentrantLock reentrantLock3 = kVar.lock;
                reentrantLock3.lock();
                try {
                    if (kVar.needsSync) {
                        kVar.needsSync = false;
                        int length = kVar.tableObserversCount.length;
                        aVarArr = new k.a[length];
                        int i11 = 0;
                        boolean z11 = false;
                        while (i11 < length) {
                            boolean z12 = kVar.tableObserversCount[i11] > 0 ? z10 : false;
                            if (z12 != kVar.tableObservedState[i11]) {
                                kVar.tableObservedState[i11] = z12;
                                aVar = z12 ? k.a.ADD : k.a.REMOVE;
                                z11 = true;
                            } else {
                                aVar = k.a.NO_OP;
                            }
                            aVarArr[i11] = aVar;
                            i11++;
                            z10 = true;
                        }
                        if (!z11) {
                            aVarArr = null;
                        }
                    } else {
                        aVarArr = null;
                    }
                    reentrantLock3.unlock();
                    if (aVarArr != null) {
                        try {
                            if (aVarArr.length != 0) {
                                g0.a aVar2 = g0.a.IMMEDIATE;
                                a aVar3 = new a(aVarArr, l0Var, g0Var, null);
                                this.f37407v = kVar;
                                this.f37405t = reentrantLock;
                                this.f37406u = 2;
                                if (g0Var.c(aVar2, aVar3, this) != objE) {
                                    kVar2 = kVar;
                                    reentrantLock2 = reentrantLock;
                                    reentrantLock = reentrantLock2;
                                    kVar = kVar2;
                                }
                                return objE;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            kVar2 = kVar;
                            reentrantLock2 = reentrantLock;
                            kVar2.inProgressSync = false;
                            throw th;
                        }
                    }
                    kVar.inProgressSync = false;
                    Unit unit2 = Unit.f21539a;
                    reentrantLock.unlock();
                    return Unit.f21539a;
                } catch (Throwable th5) {
                    reentrantLock3.unlock();
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                reentrantLock.unlock();
                throw th;
            }
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(g0 g0Var, eu.b<? super Unit> bVar) {
            return ((j) create(g0Var, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l0(@NotNull u database, @NotNull Map<String, String> shadowTablesMap, @NotNull Map<String, ? extends Set<String>> viewTables, @NotNull String[] tableNames, boolean z10, @NotNull Function1<? super Set<Integer>, Unit> onInvalidatedTablesIds) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.useTempTable = z10;
        this.onInvalidatedTablesIds = onInvalidatedTablesIds;
        this.pendingRefresh = new AtomicBoolean(false);
        this.onAllowRefresh = new Function0() { // from class: y4.k0
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l0.o());
            }
        };
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i10));
            String str2 = this.shadowTablesMap.get(tableNames[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase4, (Integer) p001kotlin.collections.k0.k(map, lowerCase3));
            }
        }
        this.observedTableStates = new k(this.tablesNames.length);
        this.observedTableVersions = new l(this.tablesNames.length);
    }

    public static final Set k(g5.d statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        Set setB = p001kotlin.collections.p0.b();
        while (statement.n3()) {
            setB.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return p001kotlin.collections.p0.a(setB);
    }

    public static final boolean o() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(m mVar, eu.b<? super Set<Integer>> bVar) {
        b bVar2;
        if (bVar instanceof b) {
            bVar2 = (b) bVar;
            int i10 = bVar2.f37357w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                bVar2.f37357w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                bVar2 = new b(bVar);
            }
        } else {
            bVar2 = new b(bVar);
        }
        Object objA = bVar2.f37355u;
        Object objE = fu.c.e();
        int i11 = bVar2.f37357w;
        if (i11 == 0) {
            zt.o.b(objA);
            Function1 function1 = new Function1() { // from class: y4.j0
                @Override // p001kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l0.k((g5.d) obj);
                }
            };
            bVar2.f37354t = mVar;
            bVar2.f37357w = 1;
            objA = mVar.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", function1, bVar2);
            if (objA != objE) {
            }
            return objE;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) bVar2.f37354t;
            zt.o.b(objA);
            return set;
        }
        mVar = (m) bVar2.f37354t;
        zt.o.b(objA);
        Set set2 = (Set) objA;
        if (!set2.isEmpty()) {
            bVar2.f37354t = set2;
            bVar2.f37357w = 2;
            if (i0.b(mVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", bVar2) == objE) {
                return objE;
            }
        }
        return set2;
    }

    public final void l(@NotNull g5.b connection) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        g5.d dVarW3 = connection.w3("PRAGMA query_only");
        try {
            dVarW3.n3();
            boolean zD2 = dVarW3.d2(0);
            nu.a.a(dVarW3, null);
            if (zD2) {
                return;
            }
            g5.a.a(connection, "PRAGMA temp_store = MEMORY");
            g5.a.a(connection, "PRAGMA recursive_triggers = 1");
            g5.a.a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.useTempTable) {
                g5.a.a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                g5.a.a(connection, p001kotlin.text.x.N("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", BuildConfig.FLAVOR, false, 4, null));
            }
            this.observedTableStates.h();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                nu.a.a(dVarW3, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final dv.h<Set<String>> m(@NotNull String[] resolvedTableNames, @NotNull int[] tableIds, boolean emitInitialState) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return dv.j.w(new c(tableIds, emitInitialState, resolvedTableNames, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(eu.b<? super Set<Integer>> bVar) throws Throwable {
        d dVar;
        z4.a aVar;
        Throwable th2;
        if (bVar instanceof d) {
            dVar = (d) bVar;
            int i10 = dVar.f37377w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                dVar.f37377w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                dVar = new d(bVar);
            }
        } else {
            dVar = new d(bVar);
        }
        Object obj = dVar.f37375u;
        Object objE = fu.c.e();
        int i11 = dVar.f37377w;
        if (i11 == 0) {
            zt.o.b(obj);
            z4.a closeBarrier = this.database.getCloseBarrier();
            if (!closeBarrier.a()) {
                return q0.d();
            }
            try {
                if (!this.pendingRefresh.compareAndSet(true, false)) {
                    Set setD = q0.d();
                    closeBarrier.c();
                    return setD;
                }
                if (!this.onAllowRefresh.invoke().booleanValue()) {
                    Set setD2 = q0.d();
                    closeBarrier.c();
                    return setD2;
                }
                u uVar = this.database;
                e eVar = new e(null);
                dVar.f37374t = closeBarrier;
                dVar.f37377w = 1;
                Object objW = uVar.W(false, eVar, dVar);
                if (objW == objE) {
                    return objE;
                }
                aVar = closeBarrier;
                obj = objW;
            } catch (Throwable th3) {
                aVar = closeBarrier;
                th2 = th3;
                aVar.c();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (z4.a) dVar.f37374t;
            try {
                zt.o.b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                aVar.c();
                throw th2;
            }
        }
        Set<Integer> set = (Set) obj;
        if (!set.isEmpty()) {
            this.observedTableVersions.b(set);
            this.onInvalidatedTablesIds.invoke(set);
        }
        aVar.c();
        return set;
    }

    public final boolean p(@NotNull int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.observedTableStates.i(tableIds);
    }

    public final boolean q(@NotNull int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.observedTableStates.j(tableIds);
    }

    public final void r(@NotNull Function0<Unit> onRefreshScheduled, @NotNull Function0<Unit> onRefreshCompleted) {
        Intrinsics.checkNotNullParameter(onRefreshScheduled, "onRefreshScheduled");
        Intrinsics.checkNotNullParameter(onRefreshCompleted, "onRefreshCompleted");
        if (this.pendingRefresh.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            av.k.d(this.database.s(), new CoroutineName("Room Invalidation Tracker Refresh"), null, new f(onRefreshCompleted, null), 2, null);
        }
    }

    public final void s() {
        this.observedTableStates.k();
    }

    public final String[] t(String[] names) {
        Set setB = p001kotlin.collections.p0.b();
        for (String str : names) {
            Map<String, Set<String>> map = this.viewTables;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setB.addAll(set);
            } else {
                setB.add(str);
            }
        }
        return (String[]) p001kotlin.collections.p0.a(setB).toArray(new String[0]);
    }

    public final void u(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onAllowRefresh = function0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (y4.i0.b(r13, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e0, code lost:
    
        if (y4.i0.b(r7, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e0 -> B:28:0x00e3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(y4.m r13, int r14, eu.b<? super p001kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.l0.v(y4.m, int, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object w(y4.m r10, int r11, eu.b<? super p001kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof y4.l0.h
            if (r0 == 0) goto L13
            r0 = r12
            y4.l0$h r0 = (y4.l0.h) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            y4.l0$h r0 = new y4.l0$h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f37399y
            java.lang.Object r1 = fu.c.e()
            int r2 = r0.A
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r10 = r0.f37398x
            int r11 = r0.f37397w
            java.lang.Object r2 = r0.f37396v
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.f37395u
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f37394t
            y4.m r5 = (y4.m) r5
            zt.o.b(r12)
            r12 = r4
            goto L87
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            zt.o.b(r12)
            java.lang.String[] r12 = r9.tablesNames
            r11 = r12[r11]
            java.lang.String[] r12 = y4.l0.f37343m
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L52:
            if (r4 >= r10) goto L8b
            r5 = r2[r4]
            y4.l0$a r6 = y4.l0.INSTANCE
            java.lang.String r5 = y4.l0.Companion.a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.append(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.f37394t = r11
            r0.f37395u = r12
            r0.f37396v = r2
            r0.f37397w = r4
            r0.f37398x = r10
            r0.A = r3
            java.lang.Object r5 = y4.i0.b(r11, r5, r0)
            if (r5 != r1) goto L85
            return r1
        L85:
            r5 = r11
            r11 = r4
        L87:
            int r4 = r11 + 1
            r11 = r5
            goto L52
        L8b:
            kotlin.Unit r10 = p001kotlin.Unit.f21539a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.l0.w(y4.m, int, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object x(@NotNull eu.b<? super Unit> bVar) throws Throwable {
        i iVar;
        z4.a aVar;
        Throwable th2;
        if (bVar instanceof i) {
            iVar = (i) bVar;
            int i10 = iVar.f37404w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                iVar.f37404w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                iVar = new i(bVar);
            }
        } else {
            iVar = new i(bVar);
        }
        Object obj = iVar.f37402u;
        Object objE = fu.c.e();
        int i11 = iVar.f37404w;
        if (i11 == 0) {
            zt.o.b(obj);
            z4.a closeBarrier = this.database.getCloseBarrier();
            if (closeBarrier.a()) {
                try {
                    u uVar = this.database;
                    j jVar = new j(null);
                    iVar.f37401t = closeBarrier;
                    iVar.f37404w = 1;
                    if (uVar.W(false, jVar, iVar) == objE) {
                        return objE;
                    }
                    aVar = closeBarrier;
                    aVar.c();
                } catch (Throwable th3) {
                    aVar = closeBarrier;
                    th2 = th3;
                    aVar.c();
                    throw th2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (z4.a) iVar.f37401t;
            try {
                zt.o.b(obj);
                aVar.c();
            } catch (Throwable th4) {
                th2 = th4;
                aVar.c();
                throw th2;
            }
        }
        return Unit.f21539a;
    }

    @NotNull
    public final Pair<String[], int[]> y(@NotNull String[] names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String[] strArrT = t(names);
        int length = strArrT.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrT[i10];
            Map<String, Integer> map = this.tableIdLookup;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i10] = num.intValue();
        }
        return zt.s.a(strArrT, iArr);
    }
}
