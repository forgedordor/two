package defpackage;

import com.google.protobuf.contrib.android.ProtoParsers;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class alre {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public alre(fcsu fcsuVar) {
        this.a = new ajlc(new fcsu() { // from class: alqn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                return true;
            }
        }, fcsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static alwl c(alqm alqmVar) {
        final alwi alwiVar = (alwi) alwl.a.createBuilder();
        alwk alwkVarA = alqmVar.a();
        alwiVar.copyOnWrite();
        ((alwl) alwiVar.instance).c = alwkVarA.a();
        String strO = alqmVar.o();
        alwiVar.copyOnWrite();
        ((alwl) alwiVar.instance).h = strO;
        String strN = alqmVar.n();
        if (strN != null) {
            alwiVar.copyOnWrite();
            ((alwl) alwiVar.instance).k = strN;
        }
        String str = alqmVar.F().a;
        if (str != null) {
            alwiVar.copyOnWrite();
            ((alwl) alwiVar.instance).f = str;
        }
        String strJ = alqmVar.j();
        if (strJ != null) {
            alwiVar.copyOnWrite();
            ((alwl) alwiVar.instance).d = strJ;
        }
        String strM = alqmVar.m(true);
        if (strM != null) {
            alwiVar.copyOnWrite();
            ((alwl) alwiVar.instance).e = strM;
        }
        Optional optionalC = alqmVar.c();
        alwiVar.getClass();
        optionalC.ifPresent(new Consumer() { // from class: alqq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                alwi alwiVar2 = alwiVar;
                String str2 = (String) obj;
                alwiVar2.copyOnWrite();
                alwl alwlVar = (alwl) alwiVar2.instance;
                alwl alwlVar2 = alwl.a;
                str2.getClass();
                alwlVar.g = str2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        alqmVar.f().map(new Function() { // from class: alqr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((crnc) obj).toString();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).ifPresent(new Consumer() { // from class: alqs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                alwi alwiVar2 = alwiVar;
                String str2 = (String) obj;
                alwiVar2.copyOnWrite();
                alwl alwlVar = (alwl) alwiVar2.instance;
                alwl alwlVar2 = alwl.a;
                str2.getClass();
                alwlVar.j = str2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        alqmVar.g().ifPresent(new Consumer() { // from class: alqt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                alwi alwiVar2 = alwiVar;
                String str2 = (String) obj;
                alwiVar2.copyOnWrite();
                alwl alwlVar = (alwl) alwiVar2.instance;
                alwl alwlVar2 = alwl.a;
                str2.getClass();
                alwlVar.l = str2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        alqmVar.e().ifPresent(new Consumer() { // from class: alqu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                alwi alwiVar2 = alwiVar;
                aubq aubqVar = (aubq) obj;
                alwiVar2.copyOnWrite();
                alwl alwlVar = (alwl) alwiVar2.instance;
                alwl alwlVar2 = alwl.a;
                aubqVar.getClass();
                alwlVar.i = aubqVar;
                alwlVar.b |= 1;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return (alwl) alwiVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static evwl d(alqm alqmVar) {
        return new ProtoParsers.InternalDontUse(null, c(alqmVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final alqm a(evwl evwlVar) {
        return b((alwl) evwlVar.a(alwl.a, evrr.a()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final alqm b(final alwl alwlVar) {
        final Optional optionalEmpty;
        aubq aubqVar = alwlVar.i;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        if ((aubqVar.b & 2) == 0) {
            optionalEmpty = Optional.empty();
        } else {
            aubq aubqVar2 = alwlVar.i;
            if (((aubqVar2 == null ? aubq.a : aubqVar2).b & 1) != 0) {
                if (aubqVar2 == null) {
                    aubqVar2 = aubq.a;
                }
                optionalEmpty = Optional.of(aubqVar2);
            }
        }
        final Optional optionalEmpty2 = alwlVar.g.isEmpty() ? Optional.empty() : Optional.of(alwlVar.g);
        final Optional optionalEmpty3 = alwlVar.j.isEmpty() ? Optional.empty() : Optional.of(new crnc(Integer.parseInt(alwlVar.j)));
        final Optional optionalFilter = Optional.of(alwlVar.l).filter(new Predicate() { // from class: alqv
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
                return !((String) obj).isEmpty();
            }
        });
        alql alqlVar = (alql) this.a.b();
        alwlVar.getClass();
        return alqlVar.c(new ejxr() { // from class: alqx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return alwlVar.d;
            }
        }, new ejxr() { // from class: alqy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return alwlVar.k;
            }
        }, new ejxr() { // from class: alqz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return optionalEmpty2;
            }
        }, new ejxr() { // from class: alra
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return alwlVar.e;
            }
        }, new ejxr() { // from class: alrb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return alwlVar.h;
            }
        }, new ejxr() { // from class: alrc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return optionalEmpty;
            }
        }, new ejxr() { // from class: alrd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return new alqj(alwlVar.f);
            }
        }, new ejxr() { // from class: alqo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                alwk alwkVarB = alwk.b(alwlVar.c);
                return alwkVarB == null ? alwk.UNRECOGNIZED : alwkVarB;
            }
        }, new ejxr() { // from class: alqp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return optionalEmpty3;
            }
        }, new ejxr() { // from class: alqw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return optionalFilter;
            }
        });
    }
}
