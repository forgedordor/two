package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgkh {
    public static final ekhx a = ekhx.r(cjtq.OTP_TIMEOUT, cjtq.OTP_THROTTLED);
    public final dgrs b;
    public final diep c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgkh(dgrs dgrsVar, diep diepVar) {
        this.b = dgrsVar;
        this.c = diepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(String str, String str2, int i) {
        Optional optionalI = this.b.i(str, ewpa.SIM);
        return optionalI.isPresent() && ((cjtu) optionalI.get()).c.equals(str2) && Collection.EL.stream(((cjtu) optionalI.get()).d).filter(new Predicate() { // from class: dgkf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                cjtt cjttVar = (cjtt) obj;
                ekhx ekhxVar = dgkh.a;
                if ((cjttVar.b & 2) == 0) {
                    return false;
                }
                ekhx ekhxVar2 = dgkh.a;
                cjtr cjtrVar = cjttVar.d;
                if (cjtrVar == null) {
                    cjtrVar = cjtr.a;
                }
                cjtq cjtqVarB = cjtq.b(cjtrVar.e);
                if (cjtqVarB == null) {
                    cjtqVarB = cjtq.UNRECOGNIZED;
                }
                return ekhxVar2.contains(cjtqVarB);
            }
        }).count() >= ((long) i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(final String str, final ewpa ewpaVar, String str2, cjtq cjtqVar) {
        Optional optionalOf;
        int iB;
        Optional optionalEmpty;
        Optional optionalI = this.b.i(str, ewpaVar);
        if (optionalI.isEmpty()) {
            return;
        }
        Object obj = optionalI.get();
        Optional optionalEmpty2 = Optional.empty();
        if (str2 == null) {
            optionalEmpty = Optional.empty();
        } else {
            cjtu cjtuVar = (cjtu) obj;
            ArrayList arrayListA = ekjz.a(cjtuVar.d);
            if (cjtuVar.d.isEmpty()) {
                optionalOf = Optional.empty();
            } else {
                cjtt cjttVar = (cjtt) ekis.j(cjtuVar.d);
                cjto cjtoVar = cjttVar.c;
                if (cjtoVar == null) {
                    cjtoVar = cjto.a;
                }
                optionalOf = (cjtoVar.d.equals(str2) && (iB = cjts.b(cjttVar.e)) != 0 && iB == 3) ? Optional.of(cjttVar) : Optional.empty();
            }
            if (optionalOf.isEmpty()) {
                optionalEmpty = Optional.empty();
            } else {
                cjto cjtoVar2 = ((cjtt) optionalOf.get()).c;
                if (cjtoVar2 == null) {
                    cjtoVar2 = cjto.a;
                }
                if (cjtoVar2.d.equals(str2)) {
                    cjtp cjtpVar = (cjtp) cjtr.a.createBuilder();
                    cjtpVar.copyOnWrite();
                    cjtr cjtrVar = (cjtr) cjtpVar.instance;
                    cjtrVar.e = cjtqVar.a();
                    cjtrVar.b |= 4;
                    evvp evvpVarC = evxc.c(this.c.f().toEpochMilli());
                    cjtpVar.copyOnWrite();
                    cjtr cjtrVar2 = (cjtr) cjtpVar.instance;
                    evvpVarC.getClass();
                    cjtrVar2.c = evvpVarC;
                    cjtrVar2.b |= 1;
                    optionalEmpty2.isPresent();
                    cjtm cjtmVar = (cjtm) cjtt.a.createBuilder((evsn) optionalOf.get());
                    cjtr cjtrVar3 = (cjtr) cjtpVar.build();
                    cjtmVar.copyOnWrite();
                    cjtt cjttVar2 = (cjtt) cjtmVar.instance;
                    cjtrVar3.getClass();
                    cjttVar2.d = cjtrVar3;
                    cjttVar2.b |= 2;
                    arrayListA.set(arrayListA.size() - 1, (cjtt) cjtmVar.build());
                    cjtl cjtlVar = (cjtl) cjtu.a.createBuilder((evsn) obj);
                    cjtlVar.copyOnWrite();
                    ((cjtu) cjtlVar.instance).d = cjtu.emptyProtobufList();
                    cjtlVar.a(arrayListA);
                    optionalEmpty = Optional.of(cjtlVar.build());
                }
            }
        }
        optionalEmpty.ifPresent(new Consumer() { // from class: dgkg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj2) {
                this.a.b.u(str, ewpaVar, (cjtu) obj2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
