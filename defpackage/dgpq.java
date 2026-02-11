package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dgpq implements Function {
    public final /* synthetic */ dgqp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [dgqp.<init>(fcsu, eosc, eosc, java.util.Set, java.util.Set, java.util.Set, j$.util.Optional, java.util.List, dgia, dgio, fcsu, fcsu, cmlb, dhkw, cjpk, java.util.Set, awyu, fcsu, fcsu):void, dgqp.H(j$.util.Optional, dggn):void] */
    public /* synthetic */ dgpq(dgqp dgqpVar) {
        this.a = dgqpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo536andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.a.e.a((dgiq) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }
}
