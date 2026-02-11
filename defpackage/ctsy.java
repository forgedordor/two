package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.startchat.chip.ChipData;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctsy implements ctrq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl");
    private final asdw A;
    private final fdvc B;
    private final fdvc C;
    private final fdvc D;
    private final fdvc E;
    private final fdvc F;
    private final fduf G;
    private final fdvc H;
    private final fdvc I;
    public final fdjx b;
    public final Context c;
    public final ctro d;
    public final ConversationId e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final cudy i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final asdt o;
    public final asgz p;
    public final afzx q;
    public final ardj r;
    public final lwn s;
    public final ards t;
    public final fduf u;
    public final fduf v;
    public final fduf w;
    public final AtomicBoolean x;
    private final fcyh y;
    private final ctuu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v3 */
    public ctsy(fdjx fdjxVar, Context context, fcyh fcyhVar, ctro ctroVar, ConversationId conversationId, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cudy cudyVar, fcsu fcsuVar4, fcsu fcsuVar5, ctuu ctuuVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, asdt asdtVar, asgz asgzVar, asdw asdwVar, afzx afzxVar, ardj ardjVar, lwn lwnVar, ards ardsVar, aofc aofcVar) {
        char c;
        byte[] bArr;
        ?? r22;
        fdvc fdvcVarB;
        fdjxVar.getClass();
        context.getClass();
        fcyhVar.getClass();
        ctroVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        cudyVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        ctuuVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        ardjVar.getClass();
        aofcVar.getClass();
        this.b = fdjxVar;
        this.c = context;
        this.y = fcyhVar;
        this.d = ctroVar;
        this.e = conversationId;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = cudyVar;
        this.j = fcsuVar4;
        this.k = fcsuVar5;
        this.z = ctuuVar;
        this.l = fcsuVar6;
        this.m = fcsuVar7;
        this.n = fcsuVar8;
        this.o = asdtVar;
        this.p = asgzVar;
        this.A = asdwVar;
        this.q = afzxVar;
        this.r = ardjVar;
        this.s = lwnVar;
        this.t = ardsVar;
        if (ctroVar.b && conversationId == null) {
            throw new IllegalStateException("Check failed.");
        }
        if (ardjVar.a() && fdbq.f(lwnVar.b("has_pending_profile_photo_picker_result"), true)) {
            auvw.k(fdjxVar, null, null, new ctrs(this, null), 3);
        }
        fdvc fdvcVarA = ardjVar.a() ? fdvf.a(null) : fdtg.b(new ctsf(cudyVar.a(), this), fdjxVar, fdur.a(0L, 3), null);
        this.B = fdvcVarA;
        fdvc fdvcVarB2 = ardjVar.a() ? fdtg.b(cudyVar.a(), fdjxVar, fdur.a(0L, 3), null) : fdvf.a(null);
        this.C = fdvcVarB2;
        fduf fdufVarA = fdvf.a(ctroVar.a);
        this.u = fdufVarA;
        if (ardsVar.a()) {
            fdpl fdplVarA = cudyVar.a();
            anpj anpjVarA = aofcVar.a();
            anpjVarA.getClass();
            c = 1;
            r22 = 0;
            bArr = null;
            fdvcVarB = fdtg.b(new fdua(fdplVarA, anov.a(anpjVarA), new ctrw(this, null)), fdjxVar, fdur.a(0L, 3), false);
        } else {
            c = 1;
            bArr = null;
            r22 = 0;
            fdvcVarB = fdtg.b(new ctsi(cudyVar.a(), this), fdjxVar, fdur.a(0L, 3), false);
        }
        this.D = fdvcVarB;
        fdvc fdvcVarB3 = fdtg.b(ardjVar.a() ? new ctsl(fdvcVarB, this) : new ctso(cudyVar.a(), this), fdjxVar, fdur.a(0L, 3), context.getString(R.string.group_name_description_rcs_pending));
        this.E = fdvcVarB3;
        fduf fdufVarA2 = fdvf.a(Boolean.valueOf(ctroVar.b));
        this.v = fdufVarA2;
        fdpl fdplVarA2 = fdqq.a(new ctsr(fdufVarA));
        fdus fdusVarA = fdur.a(0L, 3);
        Boolean boolValueOf = Boolean.valueOf((boolean) r22);
        fdvc fdvcVarB4 = fdtg.b(fdplVarA2, fdjxVar, fdusVarA, boolValueOf);
        this.F = fdvcVarB4;
        fduf fdufVarA3 = fdvf.a(bArr);
        this.w = fdufVarA3;
        fduf fdufVarA4 = fdvf.a(bArr);
        this.G = fdufVarA4;
        fdvc fdvcVarB5 = fdtg.b(new ctsu(fdvcVarB, this), fdjxVar, fdur.a(0L, 3), boolValueOf);
        this.H = fdvcVarB5;
        fdpl[] fdplVarArr = new fdpl[9];
        fdplVarArr[r22] = fdvcVarA;
        fdplVarArr[c] = fdufVarA;
        fdplVarArr[2] = fdvcVarB3;
        fdplVarArr[3] = fdufVarA2;
        fdplVarArr[4] = fdvcVarB4;
        fdplVarArr[5] = fdufVarA3;
        fdplVarArr[6] = fdvcVarB5;
        fdplVarArr[7] = fdvcVarB2;
        fdplVarArr[8] = fdufVarA4;
        this.I = fdtg.b(new ctsc(fdplVarArr, this), fdjxVar, fdur.a(0L, 3), new ctte(bArr));
        this.x = new AtomicBoolean();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object l(ctsy ctsyVar, cudx cudxVar, fcxy fcxyVar) {
        return ctsyVar.k(cudxVar, fcvo.a, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final Uri a() {
        return (Uri) this.G.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final String b() {
        return (String) this.u.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final fdvc c() {
        return this.I;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final void d() {
        this.v.f(true);
        ctuu ctuuVar = this.z;
        ctuuVar.b.c(8, ctuuVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final boolean e() {
        return this.d.b || ((Boolean) ctif.c.e()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final boolean f() {
        return (e() && ((Boolean) this.F.c()).booleanValue()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctrq
    public final boolean g() {
        return e() && !((Boolean) this.v.c()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Uri uri) {
        if (uri == null) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleContacts");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl", "handleProfilePhotoPickerResult", 553, "GroupNameUiAdapterImpl.kt")).q("No group icon was picked");
        } else {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleContacts");
            ekrd ekrdVar = (ekrd) ekrwVarH2;
            ekrdVar.X(cqnc.ab, uri);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl", "handleProfilePhotoPickerResult", 550, "GroupNameUiAdapterImpl.kt")).q("Group icon was picked");
            this.G.f(uri);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        if (this.x.getAndSet(true)) {
            return;
        }
        auvw.k(this.b, null, null, new ctrz(this, (String) this.u.c(), null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
    
        if (r3 == r5) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x016c, code lost:
    
        if (r3 == r5) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ac, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da A[LOOP:0: B:39:0x00d4->B:41:0x00da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010b A[LOOP:1: B:43:0x0105->B:45:0x010b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(cudx cudxVar, String str, fcxy fcxyVar) throws Throwable {
        ctrt ctrtVar;
        Iterator it;
        boolean z;
        Iterator it2;
        cudx cudxVar2 = cudxVar;
        String str2 = str;
        if (fcxyVar instanceof ctrt) {
            ctrtVar = (ctrt) fcxyVar;
            int i = ctrtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctrtVar.c = i - Integer.MIN_VALUE;
            } else {
                ctrtVar = new ctrt(this, fcxyVar);
            }
        }
        Object objL = ctrtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctrtVar.c;
        boolean z2 = false;
        if (i2 == 0) {
            fctl.b(objL);
            if (cudxVar2.a.isEmpty()) {
                this.w.f(null);
                return false;
            }
            if (((eoth) ((asdm) this.A).a.b()).a("bugle.enable_update_group_name_capitalization") && fdgn.j(str2, this.d.a, true)) {
                this.w.f(null);
                return false;
            }
            if (this.t.a()) {
                if (!((Boolean) this.D.c()).booleanValue()) {
                    return false;
                }
                List list = cudxVar2.a;
                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ctxu) this.j.b()).b(((ChipData) it.next()).a));
                    z2 = z2;
                }
                z = z2;
                ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ctxe) it2.next()).a);
                }
                ekgb ekgbVarA = ekfv.a(arrayList2);
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl", "checkIfHasDuplicateGroup", 414, "GroupNameUiAdapterImpl.kt")).w("GroupNameUiAdapter: Checking if any existing legacy group with the same participants and name, participant counts:%s, name: %s", ekgbVarA.size(), str2);
                eiju eijuVarH = ((ajln) this.g.b()).h(new akzk(ekgbVarA, null, Optional.ofNullable(str2), 1, true, new Integer(1), false, false, 194));
                eijuVarH.getClass();
                ctrtVar.e = null;
                ctrtVar.d = null;
                ctrtVar.c = 2;
                objL = fdxs.c(eijuVarH, ctrtVar);
            } else {
                ctrtVar.e = cudxVar2;
                ctrtVar.d = str2;
                ctrtVar.c = 1;
                objL = l(this, cudxVar2, ctrtVar);
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objL);
                z = false;
                final ekgb ekgbVar = (ekgb) objL;
                if (ekgbVar.isEmpty()) {
                    this.w.f(null);
                    return Boolean.valueOf(z);
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl", "checkIfHasDuplicateGroup", 438, "GroupNameUiAdapterImpl.kt")).q("GroupNameUiAdapter: Found the legacy group conversation with same participants and name");
                this.w.f(new ctrn(new fdae() { // from class: ctrr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        afzc afzcVar = (afzc) this.a.h.b();
                        ekgb ekgbVar2 = ekgbVar;
                        ekgbVar2.getClass();
                        Object objN = fcva.N(ekgbVar2);
                        objN.getClass();
                        afzcVar.j(new agbq(new agbs((ConversationId) objN, true, false, 2, null, false, false, 994)));
                        return fctx.a;
                    }
                }));
                return true;
            }
            String str3 = ctrtVar.d;
            cudx cudxVar3 = ctrtVar.e;
            fctl.b(objL);
            str2 = str3;
            cudxVar2 = cudxVar3;
        }
        if (!((Boolean) objL).booleanValue()) {
            return false;
        }
        List list2 = cudxVar2.a;
        ArrayList arrayList3 = new ArrayList(fcva.p(list2, 10));
        it = list2.iterator();
        while (it.hasNext()) {
        }
        z = z2;
        ArrayList arrayList22 = new ArrayList(fcva.p(arrayList3, 10));
        it2 = arrayList3.iterator();
        while (it2.hasNext()) {
        }
        ekgb ekgbVarA2 = ekfv.a(arrayList22);
        ekrw ekrwVarH3 = a.h();
        ekrwVarH3.X(eksq.a, "BugleContacts");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl", "checkIfHasDuplicateGroup", 414, "GroupNameUiAdapterImpl.kt")).w("GroupNameUiAdapter: Checking if any existing legacy group with the same participants and name, participant counts:%s, name: %s", ekgbVarA2.size(), str2);
        eiju eijuVarH2 = ((ajln) this.g.b()).h(new akzk(ekgbVarA2, null, Optional.ofNullable(str2), 1, true, new Integer(1), false, false, 194));
        eijuVarH2.getClass();
        ctrtVar.e = null;
        ctrtVar.d = null;
        ctrtVar.c = 2;
        objL = fdxs.c(eijuVarH2, ctrtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(cudx cudxVar, List list, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.y), new ctrv(null, this, list, cudxVar), fcxyVar);
    }
}
