package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wjc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState");
    public final wre b;
    public final woh c;
    public final aptx d;
    public final fcsu e;
    public final fdvc f;
    public final wpa g;
    private final fcyh h;
    private final fdjx i;
    private final wpk j;
    private final HashMap k;
    private final feav l;
    private Set m;
    private final feav n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wjc(fcyh fcyhVar, fdjx fdjxVar, wre wreVar, wpa wpaVar, woh wohVar, wpk wpkVar, aptx aptxVar, fcsu fcsuVar) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        wreVar.getClass();
        wohVar.getClass();
        aptxVar.getClass();
        this.h = fcyhVar;
        this.i = fdjxVar;
        this.b = wreVar;
        this.g = wpaVar;
        this.c = wohVar;
        this.j = wpkVar;
        this.d = aptxVar;
        this.e = fcsuVar;
        this.f = auyf.c(wreVar.a, fdjxVar, new fdap() { // from class: wir
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                vvw vvwVar = (vvw) obj;
                vvwVar.getClass();
                return vvwVar.b;
            }
        });
        this.k = new HashMap();
        this.l = new feaz();
        this.m = fcvq.a;
        this.n = new feaz();
        auvw.k(fdjxVar, fcyhVar, null, new wiu(this, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        if (c(r10, r0) == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, fcxy fcxyVar) throws Throwable {
        wiv wivVar;
        ArrayList arrayList;
        if (fcxyVar instanceof wiv) {
            wivVar = (wiv) fcxyVar;
            int i = wivVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wivVar.d = i - Integer.MIN_VALUE;
            } else {
                wivVar = new wiv(this, fcxyVar);
            }
        }
        Object obj = wivVar.b;
        Object obj2 = fcyl.a;
        int i2 = wivVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            List arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                vvs vvsVar = (vvs) list.get(i3);
                if (vvsVar instanceof vvp) {
                    arrayList2.add(new fcvv(i3, vvsVar));
                } else {
                    if (!(vvsVar instanceof vvr)) {
                        throw new fctg();
                    }
                    arrayList3.add(new fcvv(i3, vvsVar));
                }
            }
            wivVar.a = arrayList3;
            wivVar.d = 1;
            if (b(arrayList2, wivVar) != obj2) {
                arrayList = arrayList3;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        Object obj3 = wivVar.a;
        fctl.b(obj);
        arrayList = obj3;
        wivVar.a = null;
        wivVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        wiw wiwVar;
        feav feavVar;
        if (fcxyVar instanceof wiw) {
            wiwVar = (wiw) fcxyVar;
            int i = wiwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wiwVar.d = i - Integer.MIN_VALUE;
            } else {
                wiwVar = new wiw(this, fcxyVar);
            }
        }
        Object obj = wiwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wiwVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.l;
            wiwVar.a = list;
            wiwVar.e = (feaz) feavVar;
            wiwVar.d = 1;
            if (feavVar.b(wiwVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = wiwVar.e;
            Object obj2 = wiwVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            list = obj2;
        }
        try {
            HashMap map = this.k;
            Set setKeySet = map.keySet();
            setKeySet.getClass();
            Set setAu = fcva.au(setKeySet);
            LinkedHashSet<fcvv> linkedHashSet = new LinkedHashSet();
            for (fcvv fcvvVar : list) {
                if (!setAu.remove(fcvvVar.b)) {
                    linkedHashSet.add(fcvvVar);
                }
            }
            for (Object obj3 : setAu) {
                obj3.getClass();
                vvp vvpVar = (vvp) obj3;
                ekrg ekrgVar = a;
                ekrw ekrwVarE = ekrgVar.e();
                ekrz ekrzVar = eksq.a;
                ekrwVarE.X(ekrzVar, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState", "collectPendingAttachments", 118, "DraftAttachmentState.kt")).t("Pending attachment removed, possibly because processing finished %s", vvpVar);
                fdlr fdlrVar = (fdlr) map.remove(vvpVar);
                if (fdlrVar != null && fdlrVar.v()) {
                    ekrw ekrwVarE2 = ekrgVar.e();
                    ekrwVarE2.X(ekrzVar, "BugleComposeRow2");
                    ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState", "collectPendingAttachments", 121, "DraftAttachmentState.kt")).t("Cancelling attachment processing that was active for %s", vvpVar);
                }
                fdlrVar.getClass();
                fdlrVar.t(null);
            }
            for (fcvv fcvvVar2 : linkedHashSet) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState", "collectPendingAttachments", 127, "DraftAttachmentState.kt")).t("Pending attachment added: launching processing for %s", fcvvVar2);
                Object obj4 = fcvvVar2.b;
                map.put(obj4, auvw.k(this.i, this.h, null, new wiy((vvp) obj4, this, fcvvVar2.a, null), 2));
            }
            return fctx.a;
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0020 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:30:0x0088, B:32:0x008e, B:35:0x00a6, B:36:0x00b5, B:38:0x00bb, B:39:0x00cb, B:23:0x005b, B:24:0x0064, B:26:0x006a, B:28:0x007e, B:29:0x0082), top: B:45:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb A[Catch: all -> 0x0030, LOOP:1: B:36:0x00b5->B:38:0x00bb, LOOP_END, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:30:0x0088, B:32:0x008e, B:35:0x00a6, B:36:0x00b5, B:38:0x00bb, B:39:0x00cb, B:23:0x005b, B:24:0x0064, B:26:0x006a, B:28:0x007e, B:29:0x0082), top: B:45:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [wjc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        wix wixVar;
        feav feavVar;
        List list2;
        Iterator it;
        Iterator it2;
        if (fcxyVar instanceof wix) {
            wixVar = (wix) fcxyVar;
            int i = wixVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wixVar.e = i - Integer.MIN_VALUE;
            } else {
                wixVar = new wix(this, fcxyVar);
            }
        }
        Object obj = wixVar.c;
        fcyl fcylVar = fcyl.a;
        feaz feazVar = wixVar.e;
        try {
            if (feazVar == 0) {
                fctl.b(obj);
                feav feavVar2 = this.n;
                wixVar.a = list;
                wixVar.f = (feaz) feavVar2;
                wixVar.e = 1;
                if (feavVar2.b(wixVar) != fcylVar) {
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            if (feazVar != 1) {
                if (feazVar != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r10 = wixVar.b;
                feaz feazVar2 = wixVar.f;
                ?? r4 = wixVar.a;
                fctl.b(obj);
                feazVar = feazVar2;
                list2 = r4;
                it = r10;
                while (it.hasNext()) {
                    fcvv fcvvVar = (fcvv) it.next();
                    wixVar.a = list2;
                    wixVar.f = feazVar;
                    wixVar.b = it;
                    wixVar.e = 2;
                    if (d(fcvvVar, wixVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((vvr) ((fcvv) it2.next()).b).c);
                }
                this.m = fcva.av(arrayList);
                return fctx.a;
            }
            feaz feazVar3 = wixVar.f;
            ?? r2 = wixVar.a;
            fctl.b(obj);
            feavVar = feazVar3;
            list = r2;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (fcvv fcvvVar2 : list) {
                if (!this.m.contains(((vvr) fcvvVar2.b).c)) {
                    linkedHashSet.add(fcvvVar2);
                }
            }
            list2 = list;
            it = linkedHashSet.iterator();
            feazVar = feavVar;
            while (it.hasNext()) {
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(list2, 10));
            it2 = list2.iterator();
            while (it2.hasNext()) {
            }
            this.m = fcva.av(arrayList2);
            return fctx.a;
        } finally {
            feazVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcvv fcvvVar, fcxy fcxyVar) throws Throwable {
        wjb wjbVar;
        if (fcxyVar instanceof wjb) {
            wjbVar = (wjb) fcxyVar;
            int i = wjbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wjbVar.c = i - Integer.MIN_VALUE;
            } else {
                wjbVar = new wjb(this, fcxyVar);
            }
        }
        Object objA = wjbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wjbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarF = a.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState", "onNewProcessedAttachment", 165, "DraftAttachmentState.kt")).t("Processed attachment added: %s", fcvvVar);
            vth vthVar = (vth) this.e.b();
            vvr vvrVar = (vvr) fcvvVar.b;
            vthVar.e(vvrVar, fcvvVar.a);
            wpk wpkVar = this.j;
            wjbVar.d = fcvvVar;
            wjbVar.c = 1;
            objA = eicj.a(wpkVar.a, new wpj(wpkVar, vvrVar, null), wjbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fcvvVar = wjbVar.d;
            fctl.b(objA);
        }
        vvr vvrVar2 = (vvr) objA;
        if (vvrVar2 != null) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState", "onNewProcessedAttachment", 171, "DraftAttachmentState.kt")).t("Updating deferredSpatulaVerdict for attachment: %s", vvrVar2);
            e((vvs) fcvvVar.b, fcvvVar.a, vvrVar2);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(vvs vvsVar, int i, vvs vvsVar2) {
        auvw.k(this.i, this.h, null, new wja(vvsVar, vvsVar2, this, i, null), 2);
    }
}
