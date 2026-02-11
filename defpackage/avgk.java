package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avgk extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ avgn d;
    final /* synthetic */ avgl e;
    final /* synthetic */ cayy f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avgk(avgn avgnVar, avgl avglVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = avgnVar;
        this.e = avglVar;
        this.f = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avgk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0019 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x001c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x0006 */
    /* JADX DEBUG: Type inference failed for r0v20. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v7. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v5. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #1 {Exception -> 0x001c, blocks: (B:6:0x000e, B:41:0x00ff, B:43:0x010f, B:44:0x0126, B:46:0x012c, B:47:0x013a, B:51:0x01b6, B:48:0x018f, B:50:0x01a6, B:9:0x0015, B:19:0x0055, B:20:0x0067, B:22:0x006d, B:24:0x0082, B:26:0x00a1, B:28:0x00a7, B:25:0x0093, B:29:0x00ab, B:31:0x00bb, B:32:0x00c4, B:34:0x00ca, B:36:0x00d7, B:38:0x00dc), top: B:76:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018f A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #1 {Exception -> 0x001c, blocks: (B:6:0x000e, B:41:0x00ff, B:43:0x010f, B:44:0x0126, B:46:0x012c, B:47:0x013a, B:51:0x01b6, B:48:0x018f, B:50:0x01a6, B:9:0x0015, B:19:0x0055, B:20:0x0067, B:22:0x006d, B:24:0x0082, B:26:0x00a1, B:28:0x00a7, B:25:0x0093, B:29:0x00ab, B:31:0x00bb, B:32:0x00c4, B:34:0x00ca, B:36:0x00d7, B:38:0x00dc), top: B:76:0x0006 }] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cbcw cbcwVarM;
        avgl avglVar;
        dzub dzubVar;
        dzub dzubVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.c;
        try {
            try {
            } catch (Exception e) {
                e = e;
            }
            if (r1 == 0) {
                fctl.b(obj);
                eksl ekslVar = (eksl) avgl.a.h();
                avgn avgnVar = this.d;
                ekslVar.u("Importing contacts batch %d / %d", avgnVar.c, avgnVar.d);
                avgl avglVar2 = this.e;
                dzub dzubVarA = ((ajfo) avglVar2.g.b()).a();
                try {
                    avdr avdrVar = avglVar2.b;
                    evta evtaVar = avgnVar.b;
                    evtaVar.getClass();
                    this.a = dzubVarA;
                    this.c = 1;
                    obj = avdrVar.i(evtaVar, this);
                    if (obj != fcylVar) {
                        dzubVar2 = dzubVarA;
                    }
                    return fcylVar;
                } catch (Exception e2) {
                    e = e2;
                    r1 = dzubVarA;
                    avgl avglVar3 = this.e;
                    Object objB = avglVar3.h.b();
                    objB.getClass();
                    avbu.a((ains) objB, 3);
                    cczi ccziVar = avbs.j;
                    if (((Boolean) ccziVar.e()).booleanValue() && (!((Boolean) ccziVar.e()).booleanValue() || !avcb.a(e))) {
                        avglVar3.k(this.d);
                        throw e;
                    }
                    ((eksl) ((eksl) avgl.a.e()).g(e)).q("Caught exception while batch importing contacts. Marking WorkQueueResult as failedRetry.");
                    if (!this.f.c()) {
                        avglVar3.k(this.d);
                    }
                    cbcwVarM = cbcw.m();
                    avglVar = avglVar3;
                    dzubVar = r1;
                    ((ajfo) avglVar.g.b()).g(dzubVar, avbv.c);
                    return cbcwVarM;
                } catch (Throwable th) {
                    th = th;
                    r1 = dzubVarA;
                    ((ajfo) this.e.g.b()).g((dzub) r1, avbv.c);
                    throw th;
                }
            }
            if (r1 != 1) {
                ?? r0 = this.b;
                Object obj2 = this.a;
                fctl.b(obj);
                arrayList2 = r0;
                r1 = obj2;
                avglVar = this.e;
                if (((Boolean) avglVar.e.b()).booleanValue()) {
                    ((ajfo) avglVar.g.b()).f(avbv.h, dzua.CANCEL);
                    avgn avgnVar2 = this.d;
                    if (avgnVar2.c == avgnVar2.d) {
                        ((awlc) avglVar.i.b()).d(new Consumer() { // from class: avgj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj3) {
                                ((avhc) obj3).a();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                } else {
                    avkv avkvVar = (avkv) avkw.a.createBuilder();
                    ArrayList arrayList3 = new ArrayList(fcva.p(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(avdq.a((avdp) it.next()));
                    }
                    avkvVar.a(arrayList3);
                    avkvVar.copyOnWrite();
                    avkw avkwVar = (avkw) avkvVar.instance;
                    avkwVar.f = avko.a(5);
                    avkwVar.b |= 4;
                    avgn avgnVar3 = this.d;
                    int i = avgnVar3.c;
                    avkvVar.copyOnWrite();
                    avkw avkwVar2 = (avkw) avkvVar.instance;
                    avkwVar2.b = 1 | avkwVar2.b;
                    avkwVar2.d = i;
                    int i2 = avgnVar3.d;
                    avkvVar.copyOnWrite();
                    avkw avkwVar3 = (avkw) avkvVar.instance;
                    avkwVar3.b = 2 | avkwVar3.b;
                    avkwVar3.e = i2;
                    evsn evsnVarBuild = avkvVar.build();
                    evsnVarBuild.getClass();
                    avglVar.f.a((avkw) evsnVarBuild);
                    ((eksl) avgl.a.h()).q("Enqueued contacts for ContactRecipientChangeSync");
                }
                cbcwVarM = cbcw.i();
                dzubVar = r1;
                ((ajfo) avglVar.g.b()).g(dzubVar, avbv.c);
                return cbcwVarM;
            }
            ?? r12 = this.a;
            fctl.b(obj);
            dzubVar2 = r12;
            final avgl avglVar4 = this.e;
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : (Iterable) obj) {
                avdp avdpVar = (avdp) obj3;
                if (hashSet.add(((Boolean) avglVar4.e.b()).booleanValue() ? fcwm.d(avdpVar.j, avdpVar.l, avdpVar.d, avdpVar.c) : fcwm.d(avdpVar.j, avdpVar.d, avdpVar.c))) {
                    arrayList4.add(obj3);
                }
            }
            avdm avdmVar = avglVar4.c;
            if (((Boolean) avglVar4.e.b()).booleanValue()) {
                arrayList = new ArrayList();
                for (Object obj4 : arrayList4) {
                    if (avdq.c((avdp) obj4)) {
                        arrayList.add(obj4);
                    }
                }
            } else {
                arrayList = arrayList4;
            }
            final List listB = avdmVar.b(arrayList);
            byeq byeqVar = avglVar4.j;
            final avgn avgnVar4 = this.d;
            eiju eijuVarB = byeqVar.b("BatchContactsImportHandler#upsertBatch", new Runnable() { // from class: avgi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    avgl avglVar5 = avglVar4;
                    avglVar5.c.c(listB);
                    avgn avgnVar5 = avgnVar4;
                    if (avgnVar5.c == avgnVar5.d) {
                        ((eksl) avgl.a.f()).q("Scheduling incremental contacts sync");
                        ((cazj) avglVar5.d.a.b()).a(cbcu.f("incremental_contacts_import", evrl.a));
                    }
                }
            });
            eijuVarB.getClass();
            this.a = dzubVar2;
            this.b = arrayList4;
            this.c = 2;
            if (fdxs.c(eijuVarB, this) != fcylVar) {
                arrayList2 = arrayList4;
                r1 = dzubVar2;
                avglVar = this.e;
                if (((Boolean) avglVar.e.b()).booleanValue()) {
                }
                cbcwVarM = cbcw.i();
                dzubVar = r1;
                ((ajfo) avglVar.g.b()).g(dzubVar, avbv.c);
                return cbcwVarM;
            }
            return fcylVar;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avgk(this.d, this.e, this.f, fcxyVar);
    }
}
