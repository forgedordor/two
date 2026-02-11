package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxit implements dxif {
    public final fcsu b;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final Context j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fdjx n;
    private static final eksp c = eksp.c("GnpSdk");
    public static final Set a = fcwm.d(1, 2, 3);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxit(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, Context context, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        context.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fdjxVar.getClass();
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = context;
        this.k = fcsuVar7;
        this.l = fcsuVar8;
        this.b = fcsuVar9;
        this.m = fcsuVar10;
        this.n = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k() {
        ejwi ejwiVar = (ejwi) ((eyig) this.l).a;
        if (ejwiVar.g()) {
            ((dxie) ejwiVar.c()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final byte[] l(byte[] bArr, boolean z, dxid dxidVar) {
        fcsu fcsuVar = this.g;
        long epochMilli = ((diep) fcsuVar.b()).f().toEpochMilli();
        dxft dxftVarA = ((dxky) this.i.b()).a(bArr);
        ((ecog) ((dxtx) this.k.b()).e.get()).b(((diep) fcsuVar.b()).f().toEpochMilli() - epochMilli, this.j.getPackageName(), Boolean.valueOf(dxftVarA.g()));
        if (dxftVarA instanceof dxfx) {
            return (byte[]) ((dxfx) dxftVarA).a;
        }
        ((eksl) ((eksl) c.j()).g(dxftVarA.f())).q("Payload decompression failed.");
        int i = true != z ? 62 : 61;
        dxkt dxktVar = (dxkt) this.e.b();
        dxku dxkuVarA = ((dxkw) this.f.b()).a(i);
        evdg evdgVarK = dxidVar.k();
        evdgVarK.getClass();
        dxkuVarA.a(evdgVarK);
        dxktVar.a(dxkuVarA);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final dxih m(dxid dxidVar, boolean z) {
        byte[] bArrDecode;
        evih evihVarA;
        eksp ekspVar = dxig.a;
        String strC = dxidVar.c();
        if (strC == null) {
            evihVarA = null;
        } else {
            try {
                bArrDecode = Base64.decode(strC, 1);
            } catch (IllegalArgumentException e) {
                ((eksl) ((eksl) dxig.a.i()).g(e)).q("Failed to decode payload string into bytes.");
                bArrDecode = null;
            }
            evihVarA = dxig.a(bArrDecode);
        }
        if (evihVarA != null) {
            return new dxih(evihVarA, true == z ? 3 : 1);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final void a(Intent intent, dxfy dxfyVar, long j) {
        dxfyVar.getClass();
        d(dxid.j(intent), dxfyVar, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final boolean b(Intent intent) {
        if (!fdbq.f("com.google.android.c2dm.intent.RECEIVE", intent.getAction())) {
            return false;
        }
        ekrw ekrwVarO = c.o();
        String action = intent.getAction();
        Bundle extras = intent.getExtras();
        StringBuilder sb = new StringBuilder("Extras: [\n");
        if (extras != null) {
            for (String str : extras.keySet()) {
                sb.append(str);
                sb.append(" : ");
                sb.append(extras.get(str));
                sb.append('\n');
            }
        }
        sb.append("]");
        ekrwVarO.D("onReceive: %s \n %s", action, sb.toString());
        dxid dxidVarJ = dxid.j(intent);
        int i = ((dxib) dxidVarJ).b - 1;
        return (i == 0 || i == 1) ? dxidVarJ.l() : i == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxif
    public final Object c(dxid dxidVar, dxfy dxfyVar, long j, fcxy fcxyVar) throws Throwable {
        Object objA;
        c.o().q("Handling an FCM message in the PushIntentHandler.");
        long jA = ((diep) this.g.b()).a();
        dxkt dxktVar = (dxkt) this.e.b();
        dxku dxkuVarB = ((dxkw) this.f.b()).b(34);
        evdg evdgVarK = dxidVar.k();
        evdgVarK.getClass();
        dxkuVarB.a(evdgVarK);
        ((dxkx) dxkuVarB).k = j;
        dxktVar.a(dxkuVarB);
        int i = ((dxib) dxidVar).b - 1;
        if (i == 0 || i == 1) {
            Object objG = g(dxidVar, dxfyVar, j, jA, fcxyVar);
            if (objG == fcyl.a) {
                return objG;
            }
        } else if (i == 2) {
            ejwi ejwiVar = (ejwi) ((eyig) this.b).a;
            if (ejwiVar.g() && (objA = ((dxfg) ejwiVar.c()).a()) == fcyl.a) {
                return objA;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxif
    public final void d(dxid dxidVar, dxfy dxfyVar, long j) {
        c.o().q("Handling an FCM message in the PushIntentHandler.");
        long jA = ((diep) this.g.b()).a();
        dxkt dxktVar = (dxkt) this.e.b();
        dxku dxkuVarB = ((dxkw) this.f.b()).b(34);
        evdg evdgVarK = dxidVar.k();
        evdgVarK.getClass();
        dxkuVarB.a(evdgVarK);
        ((dxkx) dxkuVarB).k = j;
        dxktVar.a(dxkuVarB);
        int i = ((dxib) dxidVar).b - 1;
        if (i == 0 || i == 1) {
        } else if (i == 2 && ((ejwi) ((eyig) this.b).a).g()) {
            fdim.a(fcyi.a, new dxiq(this, null));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(evqs evqsVar, boolean z, dxid dxidVar, fcxy fcxyVar) throws Throwable {
        dxij dxijVar;
        Object obj;
        byte[] bArrL;
        if (fcxyVar instanceof dxij) {
            dxijVar = (dxij) fcxyVar;
            int i = dxijVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxijVar.e = i - Integer.MIN_VALUE;
            } else {
                dxijVar = new dxij(this, fcxyVar);
            }
        }
        Object objI = dxijVar.c;
        Object obj2 = fcyl.a;
        int i2 = dxijVar.e;
        if (i2 == 0) {
            fctl.b(objI);
            evqsVar.I().getClass();
            dxijVar.b = dxidVar;
            dxijVar.a = z;
            dxijVar.e = 1;
            objI = i(z, dxidVar, dxijVar);
            obj = dxidVar;
            if (objI == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = dxijVar.a;
            Object obj3 = dxijVar.b;
            fctl.b(objI);
            obj = obj3;
        }
        byte[] bArr = (byte[]) objI;
        if (bArr == null || (bArrL = l(bArr, z, (dxid) obj)) == null) {
            return null;
        }
        eksp ekspVar = dxig.a;
        return dxig.a(bArrL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v16, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dxid dxidVar, fcxy fcxyVar) throws Throwable {
        dxik dxikVar;
        evif evifVar;
        boolean z;
        evif evifVar2;
        dxid dxidVar2;
        boolean z2;
        String strC;
        evih evihVarA;
        int iA;
        if (fcxyVar instanceof dxik) {
            dxikVar = (dxik) fcxyVar;
            int i = dxikVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxikVar.e = i - Integer.MIN_VALUE;
            } else {
                dxikVar = new dxik(this, fcxyVar);
            }
        }
        Object obj = dxikVar.c;
        Object obj2 = fcyl.a;
        int i2 = dxikVar.e;
        int i3 = 2;
        if (i2 == 0) {
            fctl.b(obj);
            byte[] bArrF = dxidVar.f();
            if (bArrF != null) {
                eksp ekspVar = dxig.a;
                try {
                    evifVar = (evif) evsn.parseFrom(evif.a, bArrF, evrr.a());
                } catch (evtj e) {
                    ((eksl) ((eksl) dxig.a.i()).g(e)).q("Failed to parse AndroidFcmPayload proto.");
                }
                if (evifVar != null) {
                    return m(dxidVar, false);
                }
                boolean zH = evifVar.d.H();
                z = !zH;
                if (!zH) {
                    boolean z3 = (evid.a(evifVar.b) == 3 && ((strC = dxidVar.c()) == null || strC.length() == 0)) ? false : true;
                    evqs evqsVar = evifVar.d;
                    evqsVar.getClass();
                    dxikVar.a = dxidVar;
                    dxikVar.f = evifVar;
                    dxikVar.b = 1;
                    dxikVar.e = 1;
                    Object objE = e(evqsVar, z3, dxidVar, dxikVar);
                    if (objE == obj2) {
                        return obj2;
                    }
                    evifVar2 = evifVar;
                    obj = objE;
                    dxidVar2 = dxidVar;
                    z2 = z;
                }
                int i4 = !z ? 3 : 1;
                int i5 = evifVar.b;
                iA = evid.a(i5);
                if (iA != 0) {
                    throw null;
                }
                int i6 = iA - 1;
                if (i6 == 0) {
                    evih evihVar = i5 == 1 ? (evih) evifVar.c : evih.a;
                    evihVar.getClass();
                    return new dxih(evihVar, i4);
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        return m(dxidVar, true == z);
                    }
                    throw new fctg();
                }
                evqs evqsVar2 = i5 == 3 ? (evqs) evifVar.c : evqs.b;
                evqsVar2.getClass();
                byte[] bArrI = evqsVar2.I();
                bArrI.getClass();
                byte[] bArrL = l(bArrI, false, dxidVar);
                if (bArrL == null) {
                    return null;
                }
                eksp ekspVar2 = dxig.a;
                evihVarA = dxig.a(bArrL);
                if (evihVarA == null) {
                    return null;
                }
                i3 = i4;
            } else {
                evifVar = null;
                if (evifVar != null) {
                }
            }
            return new dxih(evihVarA, i3);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i7 = dxikVar.b;
        evifVar2 = dxikVar.f;
        Object obj3 = dxikVar.a;
        fctl.b(obj);
        dxidVar2 = obj3;
        z2 = i7;
        evihVarA = (evih) obj;
        if (evihVarA == null) {
            z = z2;
            dxidVar = dxidVar2;
            evifVar = evifVar2;
            if (!z) {
            }
            int i52 = evifVar.b;
            iA = evid.a(i52);
            if (iA != 0) {
            }
        }
        return new dxih(evihVarA, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:133:0x03ca) to fix multi-entry loop: BACK_EDGE: B:133:0x03ca -> B:134:0x03dc */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:147:0x03dc */
    /* JADX WARN: Can't wrap try/catch for region: R(11:118|141|119|120|143|121|122|145|123|(5:125|134|135|116|(2:136|137)(0))|138) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x03c1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03c3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03ca, code lost:
    
        ((defpackage.eksl) ((defpackage.eksl) defpackage.dxit.c.j()).g(r0)).q("Error while waiting for SystemTrayPushHandler to complete.");
        r2 = defpackage.fctx.a;
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0169, code lost:
    
        if (r4.length() > 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0175, code lost:
    
        if (r4.length() <= 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0178, code lost:
    
        r2 = ((defpackage.dxkw) r20.f.b()).a(10);
        r3 = r0.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0186, code lost:
    
        if (r3 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0188, code lost:
    
        r3 = defpackage.evjg.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018a, code lost:
    
        r3.getClass();
        r2.c(r3);
        r3 = r14.k();
        r3.getClass();
        r2.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x019e, code lost:
    
        if (defpackage.fbdc.b() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01a0, code lost:
    
        r3 = (defpackage.dxkt) r20.e.b();
        r0 = r0.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01aa, code lost:
    
        if (r0 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ac, code lost:
    
        r0 = defpackage.evjx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ae, code lost:
    
        r0 = r0.d;
        r0.getClass();
        ((defpackage.dxkx) r2).l = r0;
        r3.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01bc, code lost:
    
        r3 = (defpackage.dxkt) r20.e.b();
        r0 = r0.c;
        r0.getClass();
        ((defpackage.dxkx) r2).f = r0;
        r3.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01d1, code lost:
    
        k();
        ((defpackage.eksl) defpackage.dxit.c.j()).q("Recipient was not found on the device for this user targeted notification.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e3, code lost:
    
        return defpackage.fctx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x026b, code lost:
    
        if (r5 != false) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x03bf -> B:134:0x03dc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(dxid dxidVar, dxfy dxfyVar, long j, long j2, fcxy fcxyVar) throws Throwable {
        dxil dxilVar;
        dxfy dxfyVar2;
        long j3;
        long j4;
        dxid dxidVar2;
        dxfy dxfyVar3;
        dxih dxihVar;
        evih evihVar;
        dxft dxftVar;
        int i;
        dxhe dxheVar;
        dxiu dxiuVarA;
        dxfy dxfyVar4;
        dxil dxilVar2;
        int i2;
        Collection arrayList;
        Iterator it;
        boolean zContains;
        dxid dxidVar3 = dxidVar;
        if (fcxyVar instanceof dxil) {
            dxilVar = (dxil) fcxyVar;
            int i3 = dxilVar.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dxilVar.h = i3 - Integer.MIN_VALUE;
            } else {
                dxilVar = new dxil(this, fcxyVar);
            }
        }
        dxil dxilVar3 = dxilVar;
        Object objC = dxilVar3.f;
        Object obj = fcyl.a;
        int i4 = dxilVar3.h;
        if (i4 == 0) {
            fctl.b(objC);
            dxilVar3.a = dxidVar3;
            dxfyVar2 = dxfyVar;
            dxilVar3.b = dxfyVar2;
            dxilVar3.d = j;
            dxilVar3.e = j2;
            dxilVar3.h = 1;
            if (h(dxidVar3, dxilVar3) != obj) {
                j3 = j;
                j4 = j2;
            }
            return obj;
        }
        if (i4 == 1) {
            j4 = dxilVar3.e;
            j3 = dxilVar3.d;
            dxfy dxfyVar5 = (dxfy) dxilVar3.b;
            dxid dxidVar4 = (dxid) dxilVar3.a;
            fctl.b(objC);
            dxfyVar2 = dxfyVar5;
            dxidVar3 = dxidVar4;
        } else {
            if (i4 == 2) {
                j4 = dxilVar3.e;
                j3 = dxilVar3.d;
                dxfy dxfyVar6 = (dxfy) dxilVar3.b;
                dxid dxidVar5 = (dxid) dxilVar3.a;
                fctl.b(objC);
                dxfyVar3 = dxfyVar6;
                dxidVar2 = dxidVar5;
                dxihVar = (dxih) objC;
                if (dxihVar != null) {
                    ((eksl) c.i()).q("AndroidPayload is null.");
                    dxkt dxktVar = (dxkt) this.e.b();
                    dxku dxkuVarA = ((dxkw) this.f.b()).a(3);
                    evdg evdgVarK = dxidVar2.k();
                    evdgVarK.getClass();
                    dxkuVarA.a(evdgVarK);
                    dxktVar.a(dxkuVarA);
                    k();
                    return fctx.a;
                }
                dxia dxiaVar = (dxia) this.d.b();
                dxilVar3.a = dxidVar2;
                dxilVar3.b = dxfyVar3;
                dxilVar3.c = dxihVar;
                evih evihVar2 = dxihVar.a;
                dxilVar3.i = evihVar2;
                dxilVar3.d = j3;
                dxilVar3.e = j4;
                dxilVar3.h = 3;
                Object objB = dxiaVar.b(evihVar2, dxilVar3);
                if (objB != obj) {
                    objC = objB;
                    evihVar = evihVar2;
                    long j5 = j3;
                    long j6 = j4;
                    dxftVar = (dxft) objC;
                    if (dxftVar instanceof dxfo) {
                    }
                    dxheVar = (dxhe) dxftVar.c();
                    if (dxheVar == null) {
                    }
                    dxiuVarA = ((dxia) this.d.b()).a(evihVar);
                    if (dxiuVarA != dxiu.a) {
                    }
                }
                return obj;
            }
            if (i4 == 3) {
                j4 = dxilVar3.e;
                j3 = dxilVar3.d;
                evihVar = dxilVar3.i;
                dxihVar = (dxih) dxilVar3.c;
                dxfyVar3 = (dxfy) dxilVar3.b;
                dxidVar2 = (dxid) dxilVar3.a;
                fctl.b(objC);
                long j52 = j3;
                long j62 = j4;
                dxftVar = (dxft) objC;
                if (dxftVar instanceof dxfo) {
                    i = 2;
                } else {
                    i = 2;
                    ((eksl) ((eksl) c.j()).g(((dxfo) dxftVar).a())).q("Failed to get recipient account.");
                }
                dxheVar = (dxhe) dxftVar.c();
                if (dxheVar == null) {
                    if (!fbdc.b()) {
                        String str = evihVar.c;
                        str.getClass();
                    } else if ((evihVar.b & 2) != 0) {
                        evjx evjxVar = evihVar.d;
                        if (evjxVar == null) {
                            evjxVar = evjx.a;
                        }
                        String str2 = evjxVar.d;
                        str2.getClass();
                    }
                    collection = arrayList;
                    if (it.hasNext()) {
                    }
                }
                dxiuVarA = ((dxia) this.d.b()).a(evihVar);
                if (dxiuVarA != dxiu.a) {
                    dxkt dxktVar2 = (dxkt) this.e.b();
                    dxku dxkuVarA2 = ((dxkw) this.f.b()).a(3);
                    dxkuVarA2.b(dxheVar);
                    evjg evjgVar = evihVar.e;
                    if (evjgVar == null) {
                        evjgVar = evjg.a;
                    }
                    evjgVar.getClass();
                    dxkuVarA2.c(evjgVar);
                    evdg evdgVarK2 = dxidVar2.k();
                    evdgVarK2.getClass();
                    dxkuVarA2.a(evdgVarK2);
                    dxktVar2.a(dxkuVarA2);
                    ((eksl) c.i()).q("AndroidPayload doesn't have sufficient data to show the notification.");
                    k();
                    return fctx.a;
                }
                if (dxheVar != null) {
                    if (a.contains(Integer.valueOf(dxheVar.b()))) {
                        Set setI = dxheVar.i();
                        if (setI == null) {
                            setI = fcvq.a;
                        }
                        int iOrdinal = dxiuVarA.ordinal();
                        if (iOrdinal == 1) {
                            zContains = setI.contains(dxwd.a);
                        } else if (iOrdinal == i) {
                            zContains = setI.contains(dxwd.b);
                        }
                    }
                    dxkt dxktVar3 = (dxkt) this.e.b();
                    dxku dxkuVarA3 = ((dxkw) this.f.b()).a(11);
                    dxkuVarA3.b(dxheVar);
                    evjg evjgVar2 = evihVar.e;
                    if (evjgVar2 == null) {
                        evjgVar2 = evjg.a;
                    }
                    evjgVar2.getClass();
                    dxkuVarA3.c(evjgVar2);
                    evdg evdgVarK3 = dxidVar2.k();
                    evdgVarK3.getClass();
                    dxkuVarA3.a(evdgVarK3);
                    dxktVar3.a(dxkuVarA3);
                    ((eksl) c.j()).J("Recipient with account ID [%s] not registered to channel [%s], cannot receive notifications. Registration status: [%s], Notification channels: [%s].", String.valueOf(dxheVar.e()), dxiuVarA, String.valueOf(dxheVar.e()), dxheVar.i());
                    k();
                    return fctx.a;
                }
                ArrayList arrayList2 = new ArrayList();
                int i5 = evihVar.b;
                if ((i5 & 4) == 0) {
                    dxfyVar4 = dxfyVar3;
                    dxilVar2 = dxilVar3;
                    dxid dxidVar6 = dxidVar2;
                    i2 = 3;
                    if ((i5 & 8) != 0) {
                        arrayList2.add(fdil.c(this.n, null, new dxin(this, evihVar, dxheVar, dxidVar6, dxfyVar4, null), 3));
                    }
                } else if (((ejwi) ((eyig) this.b).a).g()) {
                    evih evihVar3 = evihVar;
                    dxfyVar4 = dxfyVar3;
                    dxilVar2 = dxilVar3;
                    i2 = 3;
                    evihVar = evihVar3;
                    arrayList2.add(fdil.c(this.n, null, new dxim(this, dxheVar, dxidVar2, evihVar3, dxihVar, dxfyVar4, j52, j62, null), 3));
                } else {
                    dxfyVar4 = dxfyVar3;
                    dxilVar2 = dxilVar3;
                    i2 = 3;
                    ((eksl) c.i()).q("Received a notification thread, but the system tray push handler is missing.");
                }
                evju evjuVar = evihVar.g;
                if (evjuVar == null) {
                    evjuVar = evju.a;
                }
                if (evjuVar.b > 0) {
                    if (((ejwi) ((eyig) this.b).a).g()) {
                        arrayList2.add(fdil.c(this.n, null, new dxio(this, dxheVar, evihVar, dxfyVar4, null), i2));
                    } else {
                        ((eksl) c.i()).q("Received notifications count info, but the system tray push handler is missing.");
                    }
                }
                arrayList = new ArrayList(fcva.p(arrayList2, 10));
                it = arrayList2.iterator();
                dxilVar3 = dxilVar2;
                collection = arrayList;
                if (it.hasNext()) {
                }
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Collection collection = (Collection) dxilVar3.c;
                it = (Iterator) dxilVar3.b;
                Collection collection2 = (Collection) dxilVar3.a;
                try {
                    fctl.b(objC);
                    arrayList = collection2;
                } catch (Exception e) {
                    ((eksl) ((eksl) c.j()).g(e)).q("Error while waiting for SystemTrayPushHandler to complete.");
                    objC = fctx.a;
                    arrayList = collection2;
                }
                collection.add(objC);
                collection = arrayList;
                if (it.hasNext()) {
                    fdkf fdkfVar = (fdkf) it.next();
                    try {
                    } catch (Exception e2) {
                        e = e2;
                    }
                    dxilVar3.a = collection;
                    dxilVar3.b = it;
                    dxilVar3.c = collection;
                    dxilVar3.i = null;
                    dxilVar3.h = 4;
                    objC = fdkfVar.c(dxilVar3);
                    if (objC != obj) {
                        arrayList = collection;
                        collection.add(objC);
                        collection = arrayList;
                        if (it.hasNext()) {
                            return fctx.a;
                        }
                    }
                    return obj;
                }
            }
        }
        dxilVar3.a = dxidVar3;
        dxilVar3.b = dxfyVar2;
        dxilVar3.d = j3;
        dxilVar3.e = j4;
        dxilVar3.h = 2;
        Object objF = f(dxidVar3, dxilVar3);
        if (objF != obj) {
            dxidVar2 = dxidVar3;
            dxfyVar3 = dxfyVar2;
            objC = objF;
            dxihVar = (dxih) objC;
            if (dxihVar != null) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(dxid dxidVar, fcxy fcxyVar) throws Throwable {
        dxis dxisVar;
        if (fcxyVar instanceof dxis) {
            dxisVar = (dxis) fcxyVar;
            int i = dxisVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxisVar.c = i - Integer.MIN_VALUE;
            } else {
                dxisVar = new dxis(this, fcxyVar);
            }
        }
        Object obj = dxisVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxisVar.c;
        try {
        } catch (Exception e) {
            ((eksl) ((eksl) c.j()).g(e)).q("Failed to save the key to invalidate in shared preferences.");
        }
        if (i2 == 0) {
            fctl.b(obj);
            if (((dxib) dxidVar).a != null) {
                ejwi ejwiVar = (ejwi) ((eyig) this.h).a;
                if (!ejwiVar.g()) {
                    ((eksl) c.i()).q("Can't save key to invalidate because GnpEncryptionManager is missing.");
                    return fctx.a;
                }
                dxlk dxlkVar = (dxlk) ejwiVar.c();
                dxisVar.c = 1;
                if (dxlkVar.b() == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(boolean z, dxid dxidVar, fcxy fcxyVar) throws Throwable {
        dxii dxiiVar;
        Object obj;
        long j;
        boolean z2;
        if (fcxyVar instanceof dxii) {
            dxiiVar = (dxii) fcxyVar;
            int i = dxiiVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxiiVar.f = i - Integer.MIN_VALUE;
            } else {
                dxiiVar = new dxii(this, fcxyVar);
            }
        }
        Object objA = dxiiVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dxiiVar.f;
        if (i2 == 0) {
            fctl.b(objA);
            ejwi ejwiVar = (ejwi) ((eyig) this.h).a;
            if (!ejwiVar.g()) {
                ((eksl) c.i()).q("Encrypted payload couldn't be decrypted since GnpEncryptionManager is not found.");
                return null;
            }
            long epochMilli = ((diep) this.g.b()).f().toEpochMilli();
            dxlk dxlkVar = (dxlk) ejwiVar.c();
            dxiiVar.b = dxidVar;
            dxiiVar.a = z;
            dxiiVar.c = epochMilli;
            dxiiVar.f = 1;
            objA = dxlkVar.a();
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = dxidVar;
            j = epochMilli;
            z2 = z;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = dxiiVar.c;
            z2 = dxiiVar.a;
            obj = dxiiVar.b;
            fctl.b(objA);
        }
        dxft dxftVar = (dxft) objA;
        if (dxftVar instanceof dxfo) {
            ((eksl) ((eksl) c.j()).g(((dxfo) dxftVar).a())).q("Failed to retrieve the decrypted data.");
        }
        byte[] bArr = (byte[]) dxftVar.c();
        long epochMilli2 = ((diep) this.g.b()).f().toEpochMilli() - j;
        fcsu fcsuVar = this.k;
        dxtx dxtxVar = (dxtx) fcsuVar.b();
        Context context = this.j;
        boolean z3 = bArr == null;
        String packageName = context.getPackageName();
        ecog ecogVar = (ecog) dxtxVar.d.get();
        Boolean boolValueOf = Boolean.valueOf(z3);
        ecogVar.b(epochMilli2, packageName, boolValueOf, false);
        ((ecoe) ((dxtx) fcsuVar.b()).c.get()).a(context.getPackageName(), boolValueOf, Boolean.valueOf(z2), false);
        if (bArr != null) {
            return bArr;
        }
        int i3 = true != z2 ? 59 : 58;
        dxkt dxktVar = (dxkt) this.e.b();
        dxku dxkuVarA = ((dxkw) this.f.b()).a(i3);
        evdg evdgVarK = ((dxid) obj).k();
        evdgVarK.getClass();
        dxkuVarA.a(evdgVarK);
        dxktVar.a(dxkuVarA);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r9.a(r7, r6, r8, r0) == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e9, code lost:
    
        if (r7.d() == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00eb, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(evih evihVar, dxhe dxheVar, dxid dxidVar, fcxy fcxyVar) throws Throwable {
        dxir dxirVar;
        if (fcxyVar instanceof dxir) {
            dxirVar = (dxir) fcxyVar;
            int i = dxirVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxirVar.c = i - Integer.MIN_VALUE;
            } else {
                dxirVar = new dxir(this, fcxyVar);
            }
        }
        Object obj = dxirVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxirVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                evkh evkhVar = evihVar.f;
                if (evkhVar == null) {
                    evkhVar = evkh.a;
                }
                evjs evjsVarB = evjs.b(evkhVar.c);
                if (evjsVarB == null) {
                    evjsVarB = evjs.UNKNOWN;
                }
                evjsVarB.getClass();
                if (evjsVarB == evjs.UNKNOWN || evjsVarB == evjs.SYSTEM_TRAY) {
                    ejwi ejwiVar = (ejwi) ((eyig) this.b).a;
                    if (!ejwiVar.g()) {
                        ((eksl) c.i()).t("Received %s surface instruction, but the system tray push handler is missing.", evjsVarB.name());
                        return fctx.a;
                    }
                    dxfg dxfgVar = (dxfg) ejwiVar.c();
                    evkh evkhVar2 = evihVar.f;
                    if (evkhVar2 == null) {
                        evkhVar2 = evkh.a;
                    }
                    evkhVar2.getClass();
                    dxidVar.k().getClass();
                    dxirVar.c = 1;
                } else if (evjsVarB == evjs.IN_APP) {
                    fcsu fcsuVar = this.m;
                    if (!((ejwi) fcsuVar.b()).g()) {
                        ((eksl) c.i()).q("Received an IN_APP surface instruction, but the in-app push handler is missing.");
                        return fctx.a;
                    }
                    if (dxheVar == null) {
                        ((eksl) c.j()).q("IN_APP sync instructions account must not be null.");
                        return fctx.a;
                    }
                    dsgp dsgpVar = (dsgp) ((ejwi) fcsuVar.b()).c();
                    evkh evkhVar3 = evihVar.f;
                    if (evkhVar3 == null) {
                        evkhVar3 = evkh.a;
                    }
                    evkhVar3.getClass();
                    evdg evdgVarK = dxidVar.k();
                    evdgVarK.getClass();
                    dxirVar.c = 2;
                }
            } else {
                if (i2 != 1 && i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (Exception e) {
            ((eksl) ((eksl) c.j()).g(e)).q("Could not handle in-app sync instruction.");
        }
        return fctx.a;
    }
}
