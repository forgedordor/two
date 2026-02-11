package defpackage;

import android.net.Uri;
import androidx.car.app.hardware.info.EnergyProfile;
import j$.time.Instant;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avkt extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ avkw c;
    final /* synthetic */ avku d;
    final /* synthetic */ cayy e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avkt(avkw avkwVar, avku avkuVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = avkwVar;
        this.d = avkuVar;
        this.e = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avkt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IGET, IGET, INVOKE, CHECK_CAST, INVOKE]}, finally: {[IGET, IGET, INVOKE, CHECK_CAST, INVOKE, INVOKE, CHECK_CAST, INVOKE, IF, INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:118:0x0296 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:166:0x01d6 */
    /* JADX DEBUG: Type inference failed for r10v1. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v14. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01fd A[Catch: all -> 0x0015, Exception -> 0x0298, TryCatch #0 {all -> 0x0015, blocks: (B:5:0x000e, B:83:0x01c8, B:86:0x01d3, B:88:0x01d8, B:91:0x01e1, B:112:0x0273, B:94:0x01eb, B:103:0x01fd, B:105:0x0219, B:106:0x0228, B:108:0x023b, B:123:0x029d, B:126:0x02cc, B:135:0x02e9, B:137:0x02f4, B:143:0x0310, B:148:0x031c, B:150:0x0322, B:142:0x0300, B:151:0x0332, B:99:0x01f5, B:100:0x01f8, B:109:0x0249, B:111:0x0253, B:59:0x0173, B:61:0x017f, B:64:0x0188, B:73:0x01a3, B:74:0x01a6, B:80:0x01bc), top: B:162:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0249 A[Catch: all -> 0x0015, Exception -> 0x0296, TryCatch #0 {all -> 0x0015, blocks: (B:5:0x000e, B:83:0x01c8, B:86:0x01d3, B:88:0x01d8, B:91:0x01e1, B:112:0x0273, B:94:0x01eb, B:103:0x01fd, B:105:0x0219, B:106:0x0228, B:108:0x023b, B:123:0x029d, B:126:0x02cc, B:135:0x02e9, B:137:0x02f4, B:143:0x0310, B:148:0x031c, B:150:0x0322, B:142:0x0300, B:151:0x0332, B:99:0x01f5, B:100:0x01f8, B:109:0x0249, B:111:0x0253, B:59:0x0173, B:61:0x017f, B:64:0x0188, B:73:0x01a3, B:74:0x01a6, B:80:0x01bc), top: B:162:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028b A[DONT_GENERATE, LOOP:0: B:114:0x0285->B:116:0x028b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d8 A[Catch: all -> 0x0015, Exception -> 0x0298, TryCatch #0 {all -> 0x0015, blocks: (B:5:0x000e, B:83:0x01c8, B:86:0x01d3, B:88:0x01d8, B:91:0x01e1, B:112:0x0273, B:94:0x01eb, B:103:0x01fd, B:105:0x0219, B:106:0x0228, B:108:0x023b, B:123:0x029d, B:126:0x02cc, B:135:0x02e9, B:137:0x02f4, B:143:0x0310, B:148:0x031c, B:150:0x0322, B:142:0x0300, B:151:0x0332, B:99:0x01f5, B:100:0x01f8, B:109:0x0249, B:111:0x0253, B:59:0x0173, B:61:0x017f, B:64:0x0188, B:73:0x01a3, B:74:0x01a6, B:80:0x01bc), top: B:162:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e7  */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [ekrw] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.String] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        ?? r7;
        ArrayList arrayList;
        int iB;
        dzfh dzfhVar;
        dzfh dzfhVar2;
        fcyl fcylVar = fcyl.a;
        String str2 = "ContactRecipientChangeSyncHandler.kt";
        try {
            if (this.b != 0) {
                ?? r0 = this.a;
                try {
                    fctl.b(obj);
                    str = "ContactRecipientChangeSyncHandler.kt";
                    arrayList = r0;
                    avkw avkwVar = this.c;
                    int i = avkwVar.f;
                    iB = avko.b(i);
                    if (iB == 0) {
                        iB = 1;
                    }
                    r7 = 3;
                    try {
                        if (iB - 2 == 3) {
                            avku avkuVar = this.d;
                            int iB2 = avko.b(i);
                            if (iB2 == 0) {
                                iB2 = 1;
                            }
                            if (!arrayList.isEmpty()) {
                                int i2 = iB2 - 2;
                                if (i2 == 1) {
                                    dzfhVar = avbv.n;
                                } else if (i2 != 2) {
                                    dzfhVar2 = null;
                                    if (dzfhVar2 == null) {
                                        long epochMilli = ((cogw) avkuVar.e.b()).f().toEpochMilli();
                                        long epochMilli2 = avdq.b(arrayList).toEpochMilli();
                                        if (epochMilli2 <= epochMilli) {
                                            ((dztw) avkuVar.f.b()).b(dzfhVar2, epochMilli2, epochMilli, dzua.SUCCESS);
                                            r7 = str;
                                        } else {
                                            ekrw ekrwVarJ = avku.a.j();
                                            ekrwVarJ.X(eksq.a, "BugleRecipientSync");
                                            String str3 = str;
                                            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/contacts/sync/incremental/recipient/ContactRecipientChangeSyncHandler", "logTotalIncrementalSyncLatency", 194, str3)).t("Invalid duration for %s", dzfhVar2.a);
                                            r7 = str3;
                                        }
                                    } else {
                                        r7 = str;
                                    }
                                } else {
                                    dzfhVar = avbv.p;
                                }
                                dzfhVar2 = dzfhVar;
                                if (dzfhVar2 == null) {
                                }
                            }
                        } else {
                            String str4 = str;
                            avku avkuVar2 = this.d;
                            r7 = str4;
                            if (avku.k(avkwVar)) {
                                ((dzuc) avkuVar2.d.b()).g(avbv.h, null, null, dzua.SUCCESS);
                                ((awlc) avkuVar2.g.b()).d(new Consumer() { // from class: avkr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj2) {
                                        ((avhc) obj2).a();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                r7 = str4;
                            }
                        }
                        return cbcw.i();
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r7 = "ContactRecipientChangeSyncHandler.kt";
                }
            } else {
                fctl.b(obj);
                avkw avkwVar2 = this.c;
                evtg<avlk> evtgVar = avkwVar2.c;
                evtgVar.getClass();
                ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar, 10));
                for (avlk avlkVar : evtgVar) {
                    avlkVar.getClass();
                    String str5 = avlkVar.o;
                    str5.getClass();
                    Uri uri = str5.length() > 0 ? Uri.parse(avlkVar.o) : null;
                    String str6 = avlkVar.p;
                    str6.getClass();
                    Uri uri2 = str6.length() > 0 ? Uri.parse(avlkVar.p) : null;
                    long j = avlkVar.c;
                    String str7 = str2;
                    long j2 = avlkVar.d;
                    String str8 = avlkVar.e;
                    str8.getClass();
                    String str9 = avlkVar.f;
                    str9.getClass();
                    String str10 = avlkVar.g;
                    str10.getClass();
                    String str11 = avlkVar.h;
                    str11.getClass();
                    long j3 = avlkVar.i;
                    String str12 = avlkVar.j;
                    String str13 = avlkVar.k;
                    String str14 = avlkVar.l;
                    String str15 = (str14 == null || str14.length() == 0) ? null : avlkVar.l;
                    String str16 = avlkVar.m;
                    String str17 = (str16 == null || str16.length() == 0) ? null : avlkVar.m;
                    String str18 = avlkVar.u;
                    String str19 = (str18 == null || str18.length() == 0) ? null : avlkVar.u;
                    int i3 = avlkVar.n;
                    Integer numValueOf = (avlkVar.b & 1024) != 0 ? Integer.valueOf(avlkVar.v) : null;
                    String str20 = avlkVar.q;
                    String str21 = avlkVar.r;
                    evvp evvpVar = avlkVar.s;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(evxc.a(evvpVar));
                    instantOfEpochMilli.getClass();
                    evtg<avlj> evtgVar2 = avlkVar.t;
                    evtgVar2.getClass();
                    ArrayList arrayList3 = new ArrayList(fcva.p(evtgVar2, 10));
                    for (avlj avljVar : evtgVar2) {
                        String str22 = str11;
                        long j4 = avljVar.c;
                        String str23 = avljVar.d;
                        str23.getClass();
                        arrayList3.add(new avgf(j4, str23));
                        j2 = j2;
                        str11 = str22;
                    }
                    arrayList2.add(new avdp(j, j2, str8, str9, str10, str11, j3, str12, str13, str15, str17, str19, i3, null, uri, uri2, numValueOf, str20, str21, instantOfEpochMilli, arrayList3));
                    str2 = str7;
                }
                str = str2;
                avku avkuVar3 = this.d;
                Iterator it = ((Set) avkuVar3.c.b()).iterator();
                while (it.hasNext()) {
                    ((bxkq) it.next()).c();
                }
                try {
                    if (((caxm) this.e.a()).c == 0) {
                        int iB3 = avko.b(avkwVar2.f);
                        if (iB3 == 0) {
                            iB3 = 1;
                        }
                        Object objB = avkuVar3.h.b();
                        objB.getClass();
                        int i4 = iB3 - 2;
                        avbu.c((ains) objB, (i4 == 1 || i4 == 2) ? 1 : i4 != 3 ? 4 : 3);
                    }
                    avld avldVar = (avld) avkuVar3.b.b();
                    int iB4 = avko.b(avkwVar2.f);
                    boolean z = false;
                    if (iB4 != 0 && iB4 == 5) {
                        z = true;
                    }
                    this.a = arrayList2;
                    this.b = 1;
                    if (avldVar.a(arrayList2, z, this) == fcylVar) {
                        return fcylVar;
                    }
                    arrayList = arrayList2;
                    avkw avkwVar3 = this.c;
                    int i5 = avkwVar3.f;
                    iB = avko.b(i5);
                    if (iB == 0) {
                    }
                    r7 = 3;
                    if (iB - 2 == 3) {
                    }
                    return cbcw.i();
                } catch (Exception e3) {
                    e = e3;
                    r7 = str;
                }
            }
            ekrw ekrwVarJ2 = avku.a.j();
            ekrwVarJ2.X(eksq.a, "BugleRecipientSync");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/contacts/sync/incremental/recipient/ContactRecipientChangeSyncHandler$processPendingWorkItemAsync$1", "invokeSuspend", EnergyProfile.EVCONNECTOR_TYPE_OTHER, r7)).q("Caught exception while syncing changed contacts to recipients. Marking WorkQueueResult as failedRetry.");
            avku avkuVar4 = this.d;
            avkw avkwVar4 = this.c;
            int iB5 = avko.b(avkwVar4.f);
            if (iB5 == 0) {
                iB5 = 1;
            }
            Object objB2 = avkuVar4.h.b();
            objB2.getClass();
            int i6 = iB5 - 2;
            avbu.c((ains) objB2, (i6 == 1 || i6 == 2) ? 6 : i6 != 3 ? 9 : 8);
            if (!this.e.c()) {
                int iB6 = avko.b(avkwVar4.f);
                if (iB6 != 0 && iB6 == 5) {
                    ((dzuc) avkuVar4.d.b()).g(avbv.h, null, null, dzua.ERROR);
                }
                int iB7 = avko.b(avkwVar4.f);
                if (iB7 != 0 && iB7 == 5 && avku.k(avkwVar4)) {
                    ((awlc) avkuVar4.g.b()).d(new Consumer() { // from class: avks
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj2) {
                            ((avhc) obj2).b();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
            }
            cbcw cbcwVarM = cbcw.m();
            Iterator it2 = ((Set) this.d.c.b()).iterator();
            while (it2.hasNext()) {
                ((bxkq) it2.next()).d();
            }
            return cbcwVarM;
        } finally {
            Iterator it3 = ((Set) this.d.c.b()).iterator();
            while (it3.hasNext()) {
                ((bxkq) it3.next()).d();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avkt(this.c, this.d, this.e, fcxyVar);
    }
}
