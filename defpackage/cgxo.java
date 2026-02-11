package defpackage;

import j$.util.List;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgxo implements cgxk {
    private final cgxm a;
    private final List b;
    private final List c;
    private final cgxt d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgxo(cgxm cgxmVar, List list, cgxt cgxtVar) {
        list.getClass();
        this.a = cgxmVar;
        this.b = list;
        this.d = cgxtVar;
        List listAq = fcva.aq(list);
        this.c = listAq;
        List.EL.replaceAll(listAq, new UnaryOperator() { // from class: cgxn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cgxk cgxkVar = (cgxk) obj;
                cgxkVar.getClass();
                return new cgzq(cgxkVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final Object c(Object obj, fcxy fcxyVar) {
        return this.d.a(obj, this.c, fcxyVar);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r2v0 cgxm)
      (r3v0 java.util.List)
      (wrap:cgxt:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:4) call: cgxt.<init>():void type: CONSTRUCTOR)
     A[MD:(cgxm, java.util.List, cgxt):void (m)] (LINE:4) call: cgxo.<init>(cgxm, java.util.List, cgxt):void type: THIS */
    public /* synthetic */ cgxo(cgxm cgxmVar, java.util.List list) {
        this(cgxmVar, list, new cgxt());
    }
}
