package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zan implements yst {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/doubletap/DoubleTapCallbackUiAdapterImpl");
    public final Context b;
    public final fdjx c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    private final fdjx i;
    private final ajmh j;
    private final fdpl k;
    private final fcsu l;
    private final fcsu m;
    private final fctc n;
    private final fctc o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zan(Context context, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, ajmh ajmhVar, fdpl fdplVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        ajmhVar.getClass();
        fcsuVar7.getClass();
        this.b = context;
        this.i = fdjxVar;
        this.c = fdjxVar2;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.j = ajmhVar;
        this.k = fdplVar;
        this.l = fcsuVar5;
        this.h = fcsuVar6;
        this.m = fcsuVar7;
        this.n = fctd.a(new fdae() { // from class: zac
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return (String) ((Optional) this.a.d.b()).get();
            }
        });
        this.o = fctd.a(new fdae() { // from class: zad
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return anhp.a(this.a.f());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yst
    public final fdpl a(ajlt ajltVar) {
        ajltVar.getClass();
        return new zaj(((zvz) this.l.b()).a(ajltVar, ckmx.a()), this, ajltVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r7 != r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ajlt ajltVar, fcxy fcxyVar) throws Throwable {
        zaf zafVar;
        zan zanVar;
        if (fcxyVar instanceof zaf) {
            zafVar = (zaf) fcxyVar;
            int i = zafVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zafVar.d = i - Integer.MIN_VALUE;
            } else {
                zafVar = new zaf(this, fcxyVar);
            }
        }
        Object objD = zafVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = zafVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            zafVar.e = this;
            zafVar.a = ajltVar;
            zafVar.d = 1;
            objD = d(ajltVar, zafVar);
            if (objD != fcylVar) {
                zanVar = this;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            if (objD == ckmc.REMOVE_REACTION) {
                String string = this.b.getResources().getString(R.string.double_tap_to_remove_reacton_label, f());
                string.getClass();
                return string;
            }
            String string2 = this.b.getResources().getString(R.string.double_tap_to_react_label, f());
            string2.getClass();
            return string2;
        }
        Object obj = zafVar.a;
        zanVar = zafVar.e;
        fctl.b(objD);
        zafVar.e = null;
        zafVar.a = null;
        zafVar.d = 2;
        objD = zanVar.h((anho) objD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ajlt ajltVar, fcxy fcxyVar) throws Throwable {
        zag zagVar;
        fdap fdapVar;
        if (fcxyVar instanceof zag) {
            zagVar = (zag) fcxyVar;
            int i = zagVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zagVar.c = i - Integer.MIN_VALUE;
            } else {
                zagVar = new zag(this, fcxyVar);
            }
        }
        Object obj = zagVar.a;
        Object obj2 = fcyl.a;
        int i2 = zagVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            final MessageId messageIdB = ajltVar.b();
            fdap fdapVarA = auxh.a(new fdap() { // from class: zae
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    dkkn dkknVar = (dkkn) obj3;
                    dkknVar.getClass();
                    ekrw ekrwVarH = zan.a.h();
                    ekrwVarH.X(eksq.a, "BugleDoubleTap");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/doubletap/DoubleTapCallbackUiAdapterImpl", "onDoubleTap$lambda$3", 93, "DoubleTapCallbackUiAdapterImpl.kt")).t("double tap callback is triggered. Origin is: %s", dkknVar);
                    zan zanVar = this.a;
                    auvw.k(zanVar.c, null, null, new zam(zanVar, messageIdB, null), 3);
                    return fctx.a;
                }
            }, 500L, this.i);
            zagVar.d = (auwy) fdapVarA;
            zagVar.c = 1;
            Object objB = b(ajltVar, zagVar);
            if (objB == obj2) {
                return obj2;
            }
            obj = objB;
            fdapVar = fdapVarA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdapVar = zagVar.d;
            fctl.b(obj);
        }
        return new zap(fdapVar, (String) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r8 != r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ajlt ajltVar, fcxy fcxyVar) throws Throwable {
        zak zakVar;
        ajlt ajltVar2;
        angr angrVarI;
        ajlt ajltVar3;
        angr angrVarI2;
        if (fcxyVar instanceof zak) {
            zakVar = (zak) fcxyVar;
            int i = zakVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zakVar.d = i - Integer.MIN_VALUE;
            } else {
                zakVar = new zak(this, fcxyVar);
            }
        }
        Object objA = zakVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = zakVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (((arxn) this.m.b()).a()) {
                fdpl fdplVar = this.k;
                zakVar.a = ajltVar;
                zakVar.d = 1;
                objA = fdtc.a(fdplVar, zakVar);
                ajltVar2 = ajltVar;
            } else {
                fdpl fdplVar2 = this.k;
                zakVar.a = ajltVar;
                zakVar.d = 2;
                objA = fdtc.a(fdplVar2, zakVar);
                ajltVar3 = ajltVar;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj = zakVar.a;
            fctl.b(objA);
            ajltVar2 = obj;
            aoer aoerVar = (aoer) objA;
            if (aoerVar == null || (angrVarI = ajltVar2.i()) == null) {
                return null;
            }
            return angrVarI.c(aoerVar);
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = zakVar.a;
        fctl.b(objA);
        ajltVar3 = obj2;
        aoer aoerVar2 = (aoer) objA;
        anhj anhjVarB = (aoerVar2 == null || (angrVarI2 = ajltVar3.i()) == null) ? null : angrVarI2.b(aoerVar2);
        if (anhjVarB == null) {
            return null;
        }
        return new anho(anhjVarB, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(MessageId messageId, fcxy fcxyVar) throws Throwable {
        zal zalVar;
        if (fcxyVar instanceof zal) {
            zalVar = (zal) fcxyVar;
            int i = zalVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zalVar.c = i - Integer.MIN_VALUE;
            } else {
                zalVar = new zal(this, fcxyVar);
            }
        }
        Object objC = zalVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zalVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarV = this.j.v(messageId);
            eijuVarV.getClass();
            zalVar.c = 1;
            objC = fdxs.c(eijuVarV, zalVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        if (((ajlt) objC) == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleDoubleTap");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/doubletap/DoubleTapCallbackUiAdapterImpl", "loadMessage", 133, "DoubleTapCallbackUiAdapterImpl.kt")).q("message is null");
        }
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String f() {
        return (String) this.n.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final angl g() {
        return (angl) this.o.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h(anho anhoVar) {
        anhj anhjVar = anhoVar != null ? anhoVar.a : null;
        return anhjVar == null ? ckmc.ADD_REACTION : fdbq.f(anhjVar, g()) ? ckmc.REMOVE_REACTION : ckmc.REPLACE_REACTION;
    }
}
