package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwfq implements bagx {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl");
    public final eygg b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcyh i;
    public final fcsu j;
    public final fcsu k;
    public final aubq l;
    private final fcsu m;
    private final fcyh n;
    private final fcyh o;
    private final ConversationIdType p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwfq(eygg eyggVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcyh fcyhVar, fcyh fcyhVar2, fcyh fcyhVar3, fcsu fcsuVar8, fcsu fcsuVar9, aubq aubqVar, ConversationIdType conversationIdType) {
        eyggVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcyhVar3.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        aubqVar.getClass();
        conversationIdType.getClass();
        this.b = eyggVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.m = fcsuVar7;
        this.n = fcyhVar;
        this.i = fcyhVar2;
        this.o = fcyhVar3;
        this.j = fcsuVar8;
        this.k = fcsuVar9;
        this.l = aubqVar;
        this.p = conversationIdType;
        String str = aubqVar.d;
        str.getClass();
        if (fdgn.H(str)) {
            throw new IllegalStateException("Self identity is blank.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bagx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ekhx ekhxVar, elyd elydVar, fcxy fcxyVar) throws Throwable {
        bwfo bwfoVar;
        if (fcxyVar instanceof bwfo) {
            bwfoVar = (bwfo) fcxyVar;
            int i = bwfoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwfoVar.c = i - Integer.MIN_VALUE;
            } else {
                bwfoVar = new bwfo(this, fcxyVar);
            }
        }
        Object objA = bwfoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwfoVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (ekhxVar.isEmpty()) {
                return new qao();
            }
            fcyh fcyhVarA = eicg.a(this.n);
            bwfn bwfnVar = new bwfn(null, this, ekhxVar, elydVar);
            bwfoVar.c = 1;
            objA = fdin.a(fcyhVarA, bwfnVar, bwfoVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bagx
    public final Object b(int i, bwvi bwviVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.o), new bwfp(null, this, i, bwviVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bagx
    public final void c(final aubq aubqVar, boolean z, final elyd elydVar) {
        aubqVar.getClass();
        elydVar.getClass();
        final bwjw bwjwVar = (bwjw) this.d.b();
        final String str = aubqVar.d;
        cqbd cqbdVarC = bwjw.a.c();
        cqbdVarC.I("Disabling Etouffee");
        cqbdVarC.M("normalizedDestination", str);
        cqbdVarC.B("forGroup", z);
        cqbdVarC.r();
        if (z) {
            String[] strArr = btmf.a;
            btmc btmcVar = new btmc();
            btmcVar.ap("setHasNoGroupEncryption");
            btmcVar.e(false);
            btmcVar.g(celq.a(str));
            btmcVar.b().e();
        } else {
            celq celqVar = bwjwVar.f;
            String[] strArr2 = btmf.a;
            btmc btmcVar2 = new btmc();
            btmcVar2.ap("setHasNoEncryption");
            btmcVar2.d(false);
            btmcVar2.e(false);
            btmcVar2.g(celq.a(str));
            btmcVar2.b().e();
            celqVar.f(str, false);
        }
        final aubq aubqVar2 = this.l;
        bwjwVar.g.c("Bugle.Etouffee.DisableEtouffeeUntilRefresh.Counts");
        eijx.h(new eooy() { // from class: bwjp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return bwjwVar.b(aubqVar2, ekgb.r(aubqVar), ekgb.r(str), elydVar);
            }
        }, bwjwVar.b).k(auwc.a(new cqob(new Consumer() { // from class: bwjq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                bwjw.a.p("Retrieved latest registration for disabled Etouffee");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, new Consumer() { // from class: bwjr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                bwjw.a.s("Failed to retrieve latest registration for disabled Etouffee", (Throwable) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        })), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ekhx ekhxVar, elyd elydVar, fcxy fcxyVar) throws Throwable {
        bwfm bwfmVar;
        if (fcxyVar instanceof bwfm) {
            bwfmVar = (bwfm) fcxyVar;
            int i = bwfmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwfmVar.c = i - Integer.MIN_VALUE;
            } else {
                bwfmVar = new bwfm(this, fcxyVar);
            }
        }
        Object objA = bwfmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwfmVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.i);
            bwfl bwflVar = new bwfl(null, this, ekhxVar, elydVar);
            bwfmVar.c = 1;
            objA = fdin.a(fcyhVarA, bwflVar, bwfmVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i, bwvi bwviVar) {
        ((bvus) this.m.b()).h(this.l, this.p, i, bwviVar);
    }
}
