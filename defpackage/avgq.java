package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avgq extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ avgt d;
    final /* synthetic */ avgr e;
    final /* synthetic */ cayy f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avgq(avgt avgtVar, avgr avgrVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = avgtVar;
        this.e = avgrVar;
        this.f = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avgq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0011 */
    /* JADX DEBUG: Type inference failed for r13v34. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v5. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r7v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019f A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:15:0x0058, B:16:0x006b, B:18:0x0071, B:20:0x0079, B:21:0x007c, B:23:0x008b, B:25:0x0090, B:26:0x009f, B:28:0x00a5, B:29:0x00dc, B:31:0x00e9, B:32:0x011d, B:34:0x0123, B:35:0x0136, B:42:0x014b, B:44:0x016b, B:46:0x0177, B:49:0x017e, B:50:0x0183, B:51:0x0184, B:53:0x019f, B:54:0x01a4), top: B:59:0x0007 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        avgr avgrVar;
        cczi ccziVar;
        cbcw cbcwVarM;
        Object obj4 = fcyl.a;
        ?? r1 = this.c;
        try {
            if (r1 != 0) {
                obj3 = this.b;
                obj2 = this.a;
                try {
                    fctl.b(obj);
                } catch (Exception e) {
                    e = e;
                    obj3 = dzua.ERROR;
                    avgrVar = this.e;
                    Object objB = avgrVar.e.b();
                    objB.getClass();
                    avbu.a((ains) objB, 6);
                    ccziVar = avbs.j;
                    if (((Boolean) ccziVar.e()).booleanValue() && (!((Boolean) ccziVar.e()).booleanValue() || !avcb.a(e))) {
                        avgrVar.k(this.d);
                        throw e;
                    }
                    ((eksl) ((eksl) avgr.a.e()).g(e)).q("Caught exception while batch syncing deletions. Marking WorkQueueResult as failedRetry.");
                    if (!this.f.c()) {
                        avgrVar.k(this.d);
                    }
                    cbcwVarM = cbcw.m();
                    ((dzuc) avgrVar.f.b()).f((dzub) obj2, avbv.e, null, (dzua) obj3);
                    return cbcwVarM;
                }
            } else {
                fctl.b(obj);
                eksl ekslVar = (eksl) avgr.a.h();
                avgt avgtVar = this.d;
                ekslVar.u("Syncing deletions for import, batch %d / %d", avgtVar.c, avgtVar.d);
                avgr avgrVar2 = this.e;
                dzub dzubVarD = ((dzuc) avgrVar2.f.b()).d();
                dzua dzuaVar = dzua.SUCCESS;
                try {
                    avdr avdrVar = (avdr) avgrVar2.b.b();
                    evta evtaVar = avgtVar.b;
                    evtaVar.getClass();
                    this.a = dzubVarD;
                    this.b = dzuaVar;
                    this.c = 1;
                    obj = avdrVar.k(evtaVar, this);
                    if (obj == obj4) {
                        return obj4;
                    }
                    obj2 = dzubVarD;
                    obj3 = dzuaVar;
                } catch (Exception e2) {
                    e = e2;
                    obj2 = dzubVarD;
                    obj3 = dzua.ERROR;
                    avgrVar = this.e;
                    Object objB2 = avgrVar.e.b();
                    objB2.getClass();
                    avbu.a((ains) objB2, 6);
                    ccziVar = avbs.j;
                    if (((Boolean) ccziVar.e()).booleanValue()) {
                        avgrVar.k(this.d);
                        throw e;
                    }
                    ((eksl) ((eksl) avgr.a.e()).g(e)).q("Caught exception while batch syncing deletions. Marking WorkQueueResult as failedRetry.");
                    if (!this.f.c()) {
                    }
                    cbcwVarM = cbcw.m();
                    ((dzuc) avgrVar.f.b()).f((dzub) obj2, avbv.e, null, (dzua) obj3);
                    return cbcwVarM;
                } catch (Throwable th) {
                    th = th;
                    r1 = dzubVarD;
                    obj4 = dzuaVar;
                    ((dzuc) this.e.f.b()).f((dzub) r1, avbv.e, null, (dzua) obj4);
                    throw th;
                }
            }
            List list = (List) obj;
            avgt avgtVar2 = this.d;
            evta evtaVar2 = avgtVar2.b;
            evtaVar2.getClass();
            ArrayList<Long> arrayList = new ArrayList();
            int i = 0;
            for (Object obj5 : evtaVar2) {
                int i2 = i + 1;
                if (i < 0) {
                    fcva.m();
                }
                if (!((Boolean) list.get(i)).booleanValue()) {
                    arrayList.add(obj5);
                }
                i = i2;
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
            for (Long l : arrayList) {
                avkp avkpVar = (avkp) avkq.a.createBuilder();
                l.getClass();
                long jLongValue = l.longValue();
                avkpVar.copyOnWrite();
                ((avkq) avkpVar.instance).b = jLongValue;
                long epochMilli = Instant.EPOCH.toEpochMilli();
                avkpVar.copyOnWrite();
                ((avkq) avkpVar.instance).c = epochMilli;
                arrayList2.add((avkq) avkpVar.build());
            }
            avgrVar = this.e;
            fcww fcwwVar = new fcww((byte[]) null);
            if (fcva.ay(arrayList2)) {
                avla avlaVar = (avla) avlb.a.createBuilder();
                avlaVar.a(arrayList2);
                avlaVar.copyOnWrite();
                avlb avlbVar = (avlb) avlaVar.instance;
                avlbVar.e = avll.a(6);
                avlbVar.b = 1 | avlbVar.b;
                fcwwVar.add(cbcu.f("contact_recipient_deleted_sync", (avlb) avlaVar.build()));
            }
            if (avgtVar2.c == avgtVar2.d) {
                fcwwVar.add(cbcu.f("schedule_contacts_import", evrl.a));
            }
            cbcwVarM = cbcw.j(ekfv.a(fcva.a(fcwwVar)));
            ((dzuc) avgrVar.f.b()).f((dzub) obj2, avbv.e, null, (dzua) obj3);
            return cbcwVarM;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avgq(this.d, this.e, this.f, fcxyVar);
    }
}
