package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqhp extends fcyz implements fdap {
    int a;
    final /* synthetic */ eqhr b;
    final /* synthetic */ String c;
    final /* synthetic */ eqee d;
    final /* synthetic */ eqdr e;
    final /* synthetic */ eqgk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhp(eqhr eqhrVar, String str, eqee eqeeVar, eqdr eqdrVar, eqgk eqgkVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = eqhrVar;
        this.c = str;
        this.d = eqeeVar;
        this.e = eqdrVar;
        this.f = eqgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ab A[PHI: r7
      0x00ab: PHI (r7v19 java.lang.Object) = (r7v28 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x00a8, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object eqeeVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eqhr eqhrVar = this.b;
            String str = this.c;
            eqee eqeeVar2 = this.d;
            this.a = 1;
            obj = eqhrVar.l(str, eqeeVar2.d, this);
            if (obj != eqeeVar) {
            }
            return eqeeVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i != 2) {
                ezot ezotVar = ((ezqv) obj).b;
                if (ezotVar == null) {
                    ezotVar = ezot.a;
                }
                ezotVar.getClass();
                evvh evvhVarA = eyyk.a(ezotVar);
                Optional optionalOfNullable = Optional.ofNullable(evvhVarA != null ? evvhVarA.b : null);
                evvh evvhVarB = eyyk.b(ezotVar);
                Optional optionalOfNullable2 = Optional.ofNullable(evvhVarB != null ? evvhVarB.b : null);
                final fdap fdapVar = new fdap() { // from class: eqgd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        String str2 = (String) obj2;
                        str2.getClass();
                        return new eqdp(str2);
                    }
                };
                Optional map = optionalOfNullable2.map(new Function() { // from class: eqge
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return fdapVar.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                map.getClass();
                eqeeVar = new eqee(optionalOfNullable, map, null, null, 12);
            }
            return eqeeVar;
        }
        eqhr eqhrVar2 = this.b;
        eqhrVar2.a.a(this.f.b());
        this.a = 3;
        obj = eqhrVar2.c.a((ezqt) obj, this);
        if (obj != eqeeVar) {
        }
        return eqeeVar;
        eqdr eqdrVar = this.e;
        eqee eqeeVar3 = this.d;
        this.a = 2;
        eykh eykhVarA = eykg.a((ezqs) ezqt.a.createBuilder());
        eykhVarA.c((ezpp) obj);
        eykhVarA.b(eqdrVar.a);
        ezos ezosVar = (ezos) ezot.a.createBuilder();
        ezosVar.getClass();
        final eyyj eyyjVar = new eyyj(ezosVar);
        final fdap fdapVar2 = new fdap() { // from class: eqgf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                String str2 = (String) obj2;
                str2.getClass();
                evvg evvgVar = (evvg) evvh.a.createBuilder();
                evvgVar.getClass();
                evvi.b(str2, evvgVar);
                evvh evvhVarA2 = evvi.a(evvgVar);
                ezos ezosVar2 = eyyjVar.a;
                ezosVar2.copyOnWrite();
                ezot ezotVar2 = (ezot) ezosVar2.instance;
                ezot ezotVar3 = ezot.a;
                ezotVar2.c = evvhVarA2;
                ezotVar2.b |= 1;
                return fctx.a;
            }
        };
        eqeeVar3.a.ifPresent(new Consumer() { // from class: eqgg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj2) {
                fdapVar2.invoke(obj2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        final fdap fdapVar3 = new fdap() { // from class: eqgh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                eqdp eqdpVar = (eqdp) obj2;
                eqdpVar.getClass();
                evvg evvgVar = (evvg) evvh.a.createBuilder();
                evvgVar.getClass();
                evvi.b(eqdpVar.b, evvgVar);
                evvh evvhVarA2 = evvi.a(evvgVar);
                ezos ezosVar2 = eyyjVar.a;
                ezosVar2.copyOnWrite();
                ezot ezotVar2 = (ezot) ezosVar2.instance;
                ezot ezotVar3 = ezot.a;
                ezotVar2.g = evvhVarA2;
                ezotVar2.b |= 32;
                return fctx.a;
            }
        };
        eqeeVar3.b.ifPresent(new Consumer() { // from class: eqgi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj2) {
                fdapVar3.invoke(obj2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        evsn evsnVarBuild = eyyjVar.a.build();
        evsnVarBuild.getClass();
        ezqs ezqsVar = eykhVarA.a;
        ezqsVar.copyOnWrite();
        ezqt ezqtVar = (ezqt) ezqsVar.instance;
        ezqtVar.e = (ezot) evsnVarBuild;
        ezqtVar.b |= 8;
        obj = eykhVarA.a();
        if (obj != eqeeVar) {
            eqhr eqhrVar22 = this.b;
            eqhrVar22.a.a(this.f.b());
            this.a = 3;
            obj = eqhrVar22.c.a((ezqt) obj, this);
            if (obj != eqeeVar) {
            }
        }
        return eqeeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhp(this.b, this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
