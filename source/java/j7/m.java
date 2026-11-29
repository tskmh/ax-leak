package j7;

import android.graphics.Path;
import i7.s;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class m extends a<o7.o, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o7.o f20152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f20153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f20154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Path f20155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<s> f20156m;

    public m(List<u7.a<o7.o>> list) {
        super(list);
        this.f20152i = new o7.o();
        this.f20153j = new Path();
    }

    @Override // j7.a
    public boolean p() {
        List<s> list = this.f20156m;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // j7.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Path i(u7.a<o7.o> aVar, float f10) {
        o7.o oVar = aVar.b;
        o7.o oVar2 = aVar.f33270c;
        this.f20152i.c(oVar, oVar2 == null ? oVar : oVar2, f10);
        o7.o oVarF = this.f20152i;
        List<s> list = this.f20156m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                oVarF = this.f20156m.get(size).f(oVarF);
            }
        }
        t7.j.h(oVarF, this.f20153j);
        if (this.f20123e == null) {
            return this.f20153j;
        }
        if (this.f20154k == null) {
            this.f20154k = new Path();
            this.f20155l = new Path();
        }
        t7.j.h(oVar, this.f20154k);
        if (oVar2 != null) {
            t7.j.h(oVar2, this.f20155l);
        }
        u7.c<A> cVar = this.f20123e;
        float f11 = aVar.f33274g;
        float fFloatValue = aVar.f33275h.floatValue();
        Path path = this.f20154k;
        return (Path) cVar.b(f11, fFloatValue, path, oVar2 == null ? path : this.f20155l, f10, e(), f());
    }

    public void s(List<s> list) {
        this.f20156m = list;
    }
}
