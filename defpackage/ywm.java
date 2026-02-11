package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ywm implements yvs {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/metatext/MetatextClickHandlerImpl");
    public final Context b;
    public final fdjx c;
    public final ahax d;
    public final ajmh e;
    public final fcyh f;
    public final fdpl g;
    public final afzc h;
    public final fcsu i;
    public final fdpl j;
    public final cliy k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    private final appk o;
    private final Conversation p;
    private final ywn q;
    private final eigp r;
    private final aaft s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ywm(Context context, fdjx fdjxVar, ahax ahaxVar, aaft aaftVar, appk appkVar, ajmh ajmhVar, fcyh fcyhVar, Conversation conversation, fdpl fdplVar, ywn ywnVar, afzc afzcVar, fcsu fcsuVar, fdpl fdplVar2, eigp eigpVar, cliy cliyVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        context.getClass();
        fdjxVar.getClass();
        ahaxVar.getClass();
        aaftVar.getClass();
        appkVar.getClass();
        ajmhVar.getClass();
        fcyhVar.getClass();
        conversation.getClass();
        fdplVar.getClass();
        afzcVar.getClass();
        fcsuVar.getClass();
        fdplVar2.getClass();
        eigpVar.getClass();
        cliyVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = ahaxVar;
        this.s = aaftVar;
        this.o = appkVar;
        this.e = ajmhVar;
        this.f = fcyhVar;
        this.p = conversation;
        this.g = fdplVar;
        this.q = ywnVar;
        this.h = afzcVar;
        this.i = fcsuVar;
        this.j = fdplVar2;
        this.r = eigpVar;
        this.k = cliyVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.n = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.yvs
    public final void a(ajlt ajltVar, anlb anlbVar) throws IOException {
        ajltVar.getClass();
        eieh eiehVarA = this.r.a("MetatextClickHandlerImpl#onClick");
        try {
            if (ykm.g(anlbVar)) {
                f(ajltVar);
            } else if (ykm.h(anlbVar)) {
                ywn ywnVar = this.q;
                auvw.k(((yww) ywnVar).a, null, null, new ywu((yww) ywnVar, ajltVar, null), 3);
            } else {
                auvw.k(this.c, null, null, new ywi(this, ajltVar, anlbVar, null), 3);
            }
            fczl.a(eiehVarA, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eiehVarA, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r13 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r13 != r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00af, code lost:
    
        if (r12.a(r4, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ajlt ajltVar, fcxy fcxyVar) throws Throwable {
        yvy yvyVar;
        boolean zBooleanValue;
        if (fcxyVar instanceof yvy) {
            yvyVar = (yvy) fcxyVar;
            int i = yvyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yvyVar.c = i - Integer.MIN_VALUE;
            } else {
                yvyVar = new yvy(this, fcxyVar);
            }
        }
        Object objC = yvyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yvyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (this.o.a()) {
                eiju eijuVarS = this.e.s(ekgb.r(ajltVar.b()), cdyt.METATEXT_MESSAGE_MANUAL_DELETION);
                yvyVar.c = 1;
                objC = fdxs.c(eijuVarS, yvyVar);
            } else {
                eiju eijuVarR = this.e.r(ekgb.r(ajltVar.b()));
                yvyVar.c = 2;
                objC = fdxs.c(eijuVarR, yvyVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
            objC.getClass();
            zBooleanValue = ((Boolean) objC).booleanValue();
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            fctl.b(objC);
            objC.getClass();
            zBooleanValue = ((Boolean) objC).booleanValue();
        }
        if (!zBooleanValue) {
            aaft aaftVar = this.s;
            String string = this.b.getResources().getString(R.string.delete_message_failure_toast_text);
            string.getClass();
            aafw aafwVar = new aafw(string, null, false, 0, null, 125);
            yvyVar.c = 3;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r8 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ajlt ajltVar, fcxy fcxyVar) {
        yvz yvzVar;
        if (fcxyVar instanceof yvz) {
            yvzVar = (yvz) fcxyVar;
            int i = yvzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yvzVar.c = i - Integer.MIN_VALUE;
            } else {
                yvzVar = new yvz(this, fcxyVar);
            }
        }
        Object objC = yvzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yvzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!ykm.w(ajltVar)) {
                return null;
            }
            eiju eijuVarB = this.p.h().b();
            eijuVarB.getClass();
            yvzVar.c = 1;
            objC = fdxs.c(eijuVarB, yvzVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            String strX = ((ResolvedRecipient) ((ekgb) objC).get(0)).x(false);
            return aqbw.a() ? cssf.a(strX) : strX;
        }
        fctl.b(objC);
        if (((ajlk) objC).c() != ajlj.ONE_ON_ONE) {
            return null;
        }
        eiju eijuVarB2 = this.p.i().b();
        eijuVarB2.getClass();
        yvzVar.c = 2;
        objC = fdxs.c(eijuVarB2, yvzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ResolvedRecipient resolvedRecipient, fcxy fcxyVar) {
        ywa ywaVar;
        ResolvedRecipient resolvedRecipient2;
        if (fcxyVar instanceof ywa) {
            ywaVar = (ywa) fcxyVar;
            int i = ywaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ywaVar.d = i - Integer.MIN_VALUE;
            } else {
                ywaVar = new ywa(this, fcxyVar);
            }
        }
        Object objC = ywaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ywaVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (resolvedRecipient == null) {
                return null;
            }
            eiju eijuVarB = this.p.h().b();
            eijuVarB.getClass();
            ywaVar.a = resolvedRecipient;
            ywaVar.d = 1;
            objC = fdxs.c(eijuVarB, ywaVar);
            resolvedRecipient2 = resolvedRecipient;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = ywaVar.a;
            fctl.b(objC);
            resolvedRecipient2 = obj;
        }
        if (((ajlk) objC).c() != ajlj.ONE_ON_ONE) {
            return null;
        }
        String strX = resolvedRecipient2.x(false);
        return aqbw.a() ? cssf.a(strX) : strX;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r7 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ajlt ajltVar, fcxy fcxyVar) {
        ywb ywbVar;
        Object objD;
        if (fcxyVar instanceof ywb) {
            ywbVar = (ywb) fcxyVar;
            int i = ywbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ywbVar.d = i - Integer.MIN_VALUE;
            } else {
                ywbVar = new ywb(this, fcxyVar);
            }
        }
        Object objC = ywbVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ywbVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            objD = ajltVar.d();
            if (!(objD instanceof ajmq)) {
                return true;
            }
            fdkf fdkfVarE = auvw.e(((ajmq) objD).c().n(ajna.SIMPLE));
            ywbVar.a = objD;
            ywbVar.d = 1;
            objC = fdkfVarE.c(ywbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            if (!((Boolean) objC).booleanValue()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        objD = ywbVar.a;
        fctl.b(objC);
        if (!((Boolean) objC).booleanValue()) {
            fdkf fdkfVarE2 = auvw.e(((ajmq) objD).c().n(ajna.SATELLITE));
            ywbVar.a = null;
            ywbVar.d = 2;
            objC = fdkfVarE2.c(ywbVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(ajlt ajltVar) {
        auvw.k(this.c, this.f, null, new ywl(this, ajltVar, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return dhhi.a(this.b) || ((cljh) this.k.h().c()).a();
    }
}
