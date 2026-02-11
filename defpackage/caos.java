package defpackage;

import android.text.TextUtils;
import j$.util.function.Function$CC;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caos implements bzaa {
    private final cpmc a;
    private final byrw b;
    private final autx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caos(cpmc cpmcVar, byrw byrwVar, autx autxVar) {
        this.a = cpmcVar;
        this.b = byrwVar;
        this.c = autxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final aumn a() {
        return aumn.ENCRYPTION_KEYS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final bmra b() {
        return bmra.ENCRYPTION_KEY_OBJECT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final bykl c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final eiju d(String str) {
        return TextUtils.isEmpty(str) ? this.a.F() : this.a.G(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final eiju e(pzs pzsVar) {
        final autt auttVar = autt.RESTORE;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Function function = new Function() { // from class: auny
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                aumg aumgVar = (aumg) obj;
                cqce cqceVar = aurx.a;
                autt auttVarB = autt.b(((aumq) aumgVar.instance).f);
                if (auttVarB == null) {
                    auttVarB = autt.INITIAL_SYNC_STATUS_NOT_SET;
                }
                autt auttVar2 = auttVar;
                if (auttVarB.equals(autt.RESTORE) && auttVar2.equals(autt.BACKUP)) {
                    atomicBoolean.set(true);
                }
                aumgVar.copyOnWrite();
                aumq aumqVar = (aumq) aumgVar.instance;
                aumqVar.f = auttVar2.j;
                aumqVar.b |= 4;
                return aumgVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        };
        final aurx aurxVar = this.c.a;
        return aurxVar.A(function, new Function() { // from class: aunz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                aurx aurxVar2 = aurxVar;
                aurxVar2.K();
                if (!atomicBoolean.get()) {
                    return null;
                }
                aurxVar2.M();
                return null;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final emec f() {
        return emec.RESTORE_ENCRYPTION_KEY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final /* synthetic */ String g(Object obj) {
        return ((eqnd) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzaa
    public final String h() {
        return "Encryption Keys";
    }
}
