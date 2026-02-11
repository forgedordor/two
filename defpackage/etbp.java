package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etbp extends esyv {
    private final esyd a;
    private final esyv b;
    private final Type c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etbp(esyd esydVar, esyv esyvVar, Type type) {
        this.a = esydVar;
        this.b = esyvVar;
        this.c = type;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esyv
    public final Object a(etdb etdbVar) {
        return this.b.a(etdbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.reflect.Type] */
    @Override // defpackage.esyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(etdd etddVar, Object obj) {
        esyv esyvVarC;
        ?? r0 = this.c;
        Class<?> cls = (obj == null || !((r0 instanceof Class) || (r0 instanceof TypeVariable))) ? r0 : obj.getClass();
        esyv esyvVar = this.b;
        if (cls != r0) {
            esyv esyvVarA = this.a.a(new etcz(cls));
            if (esyvVarA instanceof etbi) {
                esyv esyvVar2 = esyvVar;
                while ((esyvVar2 instanceof etbn) && (esyvVarC = ((etbn) esyvVar2).c()) != esyvVar2) {
                    esyvVar2 = esyvVarC;
                }
                if (esyvVar2 instanceof etbi) {
                }
            } else {
                esyvVar = esyvVarA;
            }
        }
        esyvVar.b(etddVar, obj);
    }
}
