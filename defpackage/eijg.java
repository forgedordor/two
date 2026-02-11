package defpackage;

import android.util.SparseArray;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eijg implements Runnable {
    public final eihg a;
    public final UUID b;
    public final String c;
    public final boolean d;
    public final eiii e;
    public final AtomicReference f;
    public ListenableFuture g;
    private final diep i;
    private final long j;
    private final Set k = new HashSet();
    int h = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eijg(eihg eihgVar, UUID uuid, String str, eiii eiiiVar, eije eijeVar, long j, boolean z, diep diepVar) {
        this.a = eihgVar;
        this.b = uuid;
        this.c = str;
        this.e = eiiiVar;
        this.j = j;
        this.d = z;
        this.i = diepVar;
        this.f = new AtomicReference(eijeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return this.i.b() - this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:95:0x00d2 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v25, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v26, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v27, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final eiim b() {
        int i;
        boolean z;
        int i2;
        eibs eibsVar;
        boolean z2;
        int i3;
        synchronized (this) {
            eije eijeVar = (eije) this.f.get();
            boolean z3 = true;
            int i4 = eijeVar.f + 1;
            eije[] eijeVarArr = new eije[i4];
            while (eijeVar != null) {
                int i5 = eijeVar.f;
                if (i5 < 0) {
                    break;
                }
                eijeVarArr[i5] = eijeVar;
                eijeVar = eijeVar.g;
            }
            eiif eiifVar = (eiif) this.e.toBuilder();
            SparseArray sparseArray = new SparseArray(i4);
            int i6 = 0;
            eije eijeVar2 = eijeVarArr[0];
            new HashMap();
            new HashMap();
            eije eijeVar3 = null;
            for (int i7 = 0; i7 < i4; i7++) {
                eije eijeVar4 = eijeVarArr[i7];
                eiez eiezVar = eijeVar4.e;
                eiev eievVarJ = eiez.j(eifh.c, eiezVar);
                if (eievVarJ.b()) {
                    ((eidh) eievVarJ.a()).a();
                    if (eijeVar4 != eijeVar2) {
                        eijeVar3 = eijeVar4;
                    }
                }
                sparseArray.append(eijeVar4.f, eiez.e(eiezVar, eijeVar4.b()));
            }
            Set set = this.k;
            int i8 = -1;
            if (!set.isEmpty()) {
                int[] iArrA = new int[i4];
                for (int i9 = 0; i9 < i4; i9++) {
                    eije eijeVar5 = eijeVarArr[i9];
                    iArrA[eijeVar5.f] = eijeVar5.a();
                }
                if (eijeVar3 != null) {
                    int i10 = eijeVar3.f;
                    iArrA[i10] = -1;
                    iArrA[0] = i10;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    iArrA = ((eifa) it.next()).a();
                }
                if (iArrA != null) {
                    BitSet bitSet = new BitSet(i4);
                    int i11 = 0;
                    boolean z4 = false;
                    while (i11 < i4) {
                        eije eijeVar6 = eijeVarArr[i11];
                        int i12 = eijeVar6.f;
                        boolean z5 = z3;
                        if (iArrA[i12] == i8) {
                            ejwl.b(!z4, "Can't have more than one root in the trace tree");
                            z4 = z5;
                        }
                        while (true) {
                            i12 = iArrA[i12];
                            if (i12 == i8 || bitSet.get(i12)) {
                                break;
                            }
                            if (i12 != eijeVar6.f) {
                                i3 = i6;
                                z2 = z5;
                            } else {
                                z2 = i6;
                                i3 = z2 ? 1 : 0;
                            }
                            ejwl.f(z2, "Detected loop in the newly constructed graph! Span %s is in the loop", eijeVar6.c);
                            bitSet.set(i12);
                            i6 = i3;
                            i8 = -1;
                        }
                        bitSet.set(eijeVar6.f);
                        i11++;
                        z3 = z5;
                        i6 = i6;
                        i8 = -1;
                    }
                    boolean z6 = z3;
                    i = i6;
                    int i13 = i;
                    i2 = i13;
                    while (i13 < i4) {
                        eije eijeVar7 = eijeVarArr[i13];
                        eiifVar.a(eijeVar7.f(this.d, iArrA[eijeVar7.f]));
                        if (!eijeVar7.d()) {
                            i2++;
                        }
                        i13++;
                    }
                    z = z6;
                } else {
                    i = 0;
                    z = false;
                    i2 = 0;
                }
            }
            if (!z) {
                for (int i14 = i; i14 < i4; i14++) {
                    eije eijeVar8 = eijeVarArr[i14];
                    eiifVar.a(eijeVar8 == eijeVar3 ? eijeVar8.f(this.d, -1) : (eijeVar3 == null || eijeVar8 != eijeVar2) ? eijeVar8.f(this.d, eijeVar8.a()) : eijeVar8.f(this.d, eijeVar3.f));
                    if (!eijeVar8.d()) {
                        i2++;
                    }
                }
            }
            int i15 = i2;
            if (this.h != 0) {
                eibz eibzVar = (eibz) eice.a.createBuilder();
                eicc eiccVar = (eicc) eicd.a.createBuilder();
                int i16 = this.h;
                eiccVar.copyOnWrite();
                eicd eicdVar = (eicd) eiccVar.instance;
                eicdVar.b |= 1;
                eicdVar.c = i16;
                eicd eicdVar2 = (eicd) eiccVar.build();
                eibzVar.copyOnWrite();
                eice eiceVar = (eice) eibzVar.instance;
                eicdVar2.getClass();
                eiceVar.c = eicdVar2;
                eiceVar.b |= 1;
                eice eiceVar2 = (eice) eibzVar.build();
                eiifVar.copyOnWrite();
                eiii eiiiVar = (eiii) eiifVar.instance;
                eiceVar2.getClass();
                eiiiVar.i = eiceVar2;
                eiiiVar.b |= 32;
            }
            String str = eijeVarArr[i].c;
            UUID uuid = this.b;
            eiii eiiiVar2 = (eiii) eiifVar.build();
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            if (eiiiVar2 == null) {
                throw new NullPointerException("Null record");
            }
            eibsVar = new eibs(str, uuid, eiiiVar2, sparseArray, i15);
        }
        return eibsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        r9 = r9 - r4.g;
        r3 = r4.d.values().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (r3.hasNext() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        r11 = (defpackage.eijg) r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        if (r11.e.g >= r9) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        r6 = ((defpackage.eosd) r4.c.b()).schedule(new defpackage.eihd(), 10, java.util.concurrent.TimeUnit.SECONDS);
        r11.getClass();
        r6.b(new defpackage.eihe(r11), defpackage.eoqg.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
    
        ((defpackage.ekrd) ((defpackage.ekrd) ((defpackage.ekrd) defpackage.eihg.a.i()).g(r0.getCause())).h("com/google/apps/tiktok/tracing/TraceManagerImpl", "handleTraceComplete", 325, "TraceManagerImpl.java")).t("Trace %s failed collection", ((defpackage.eibs) r2).a);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0217  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        eiim eiimVar;
        boolean z;
        ListenableFuture listenableFuture = this.g;
        eiim eiimVarB = b();
        boolean zIsCancelled = listenableFuture.isCancelled();
        eihg eihgVar = this.a;
        try {
            if (zIsCancelled) {
                eiii eiiiVar = ((eibs) eiimVarB).c;
                eice eiceVar = eiiiVar.i;
                if (eiceVar == null) {
                    eiceVar = eice.a;
                }
                long jA = eihgVar.b.a() - eiiiVar.g;
                eiif eiifVar = (eiif) eiiiVar.toBuilder();
                eibz eibzVar = (eibz) eiceVar.toBuilder();
                eica eicaVar = (eica) eicb.a.createBuilder();
                int i = ((eibs) eiimVarB).e;
                eicaVar.copyOnWrite();
                eicb eicbVar = (eicb) eicaVar.instance;
                eicbVar.b |= 2;
                eicbVar.d = i;
                eicaVar.copyOnWrite();
                eicb eicbVar2 = (eicb) eicaVar.instance;
                eicbVar2.b |= 1;
                eicbVar2.c = jA;
                eicb eicbVar3 = (eicb) eicaVar.build();
                eibzVar.copyOnWrite();
                eice eiceVar2 = (eice) eibzVar.instance;
                eicbVar3.getClass();
                eiceVar2.d = eicbVar3;
                eiceVar2.b |= 2;
                eice eiceVar3 = (eice) eibzVar.build();
                eiifVar.copyOnWrite();
                eiii eiiiVar2 = (eiii) eiifVar.instance;
                eiceVar3.getClass();
                eiiiVar2.i = eiceVar3;
                eiiiVar2.b |= 32;
                eiii eiiiVar3 = (eiii) eiifVar.build();
                int size = eiiiVar3.e.size() - 1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = -1; size != i2; i2 = -1) {
                    eies eiesVar = (eies) eiiiVar3.e.get(size);
                    eiimVar = eiimVarB;
                    try {
                        arrayList.add(new StackTraceElement("tk_trace", String.valueOf(eiesVar.c).concat((eiesVar.b & 32) == 0 ? " (Timed Out)" : ""), "Started After", (int) (eiesVar.f / 1000)));
                        size = ((eies) eiiiVar3.e.get(size)).e;
                        eiimVarB = eiimVar;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        ejwl.l(((eijg) eihgVar.d.remove(((eibs) eiimVar).b)) != null ? true : z);
                        throw th;
                    }
                }
                eiimVar = eiimVarB;
                z = false;
                try {
                    eiip eiipVar = new eiip(null, (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    eiip.j(eiiiVar3, Collections.singletonMap(0, eiipVar), 0, new HashMap());
                    ekrd ekrdVar = (ekrd) ((ekrd) ((ekrd) eihg.a.i()).g(eiipVar)).h("com/google/apps/tiktok/tracing/TraceManagerImpl", "handleTraceTimeout", 374, "TraceManagerImpl.java");
                    String str = ((eibs) eiimVar).a;
                    ekrdVar.I("Trace %s timed out after %d ms. Complete trace: %s", str, Long.valueOf(jA), eiiiVar3);
                    eihgVar.e(eiiiVar3, ((eibs) eiimVar).d, str);
                } catch (Throwable th2) {
                    th = th2;
                    ejwl.l(((eijg) eihgVar.d.remove(((eibs) eiimVar).b)) != null ? true : z);
                    throw th;
                }
            } else {
                try {
                    eork.q(listenableFuture);
                    eiii eiiiVar4 = ((eibs) eiimVarB).c;
                    long j = eiiiVar4.g;
                    while (true) {
                        AtomicLong atomicLong = eihgVar.e;
                        long j2 = atomicLong.get();
                        if (j > j2) {
                            if (atomicLong.compareAndSet(j2, 300000 + j)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    eihgVar.e(eiiiVar4, ((eibs) eiimVarB).d, ((eibs) eiimVarB).a);
                } catch (ExecutionException e) {
                    e = e;
                } catch (Throwable th3) {
                    th = th3;
                    eiimVar = eiimVarB;
                    z = false;
                    ejwl.l(((eijg) eihgVar.d.remove(((eibs) eiimVar).b)) != null ? true : z);
                    throw th;
                }
                eiimVar = eiimVarB;
                z = false;
            }
            ejwl.l(((eijg) eihgVar.d.remove(((eibs) eiimVar).b)) == null ? true : z);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "UnfinishedTrace@" + Integer.toHexString(System.identityHashCode(this)) + "[" + ((eibs) b()).a + "]";
    }
}
