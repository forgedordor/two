package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class orh extends owd implements opd {
    public final opq a;
    private final fcyh b;
    private int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public orh(fcyh fcyhVar, opq opqVar) {
        opqVar.getClass();
        this.b = fcyhVar;
        this.a = opqVar;
        this.c = Integer.MIN_VALUE;
        opqVar.a.a(new ore(this));
        f(new fdae() { // from class: ord
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                orh orhVar = this.a;
                orf orfVar = new orf(orhVar);
                opq opqVar2 = orhVar.a;
                opqVar2.a.b(orfVar);
                opqVar2.c();
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.opd
    public final void a(int i) {
        int i2 = this.c;
        if (i2 == Integer.MIN_VALUE || i == i2) {
            this.c = i;
            return;
        }
        throw new IllegalStateException("Page size is already set to " + this.c + '.');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    @Override // defpackage.owd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(owe oweVar) {
        Integer num;
        Object objN;
        opq opqVar = this.a;
        if (opqVar.b - 1 != 1 && (num = oweVar.b) != null) {
            List list = oweVar.a;
            int iIntValue = num.intValue();
            if (list.isEmpty()) {
                objN = null;
                if (objN != null) {
                    return opqVar.a(objN);
                }
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((owb) it.next()).b.isEmpty()) {
                        int size = iIntValue - oweVar.c;
                        int i = 0;
                        while (i < fcva.e(list) && size > fcva.e(((owb) list.get(i)).b)) {
                            size -= ((owb) list.get(i)).b.size();
                            i++;
                        }
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            List list2 = ((owb) it2.next()).b;
                            if (!list2.isEmpty()) {
                                ListIterator listIterator = list.listIterator(list.size());
                                while (listIterator.hasPrevious()) {
                                    List list3 = ((owb) listIterator.previous()).b;
                                    if (!list3.isEmpty()) {
                                        objN = size < 0 ? fcva.N(list2) : (i != fcva.e(list) || size <= fcva.e(((owb) fcva.S(list)).b)) ? ((owb) list.get(i)).b.get(size) : fcva.S(list3);
                                        if (objN != null) {
                                        }
                                    }
                                }
                                throw new NoSuchElementException("List contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                objN = null;
                if (objN != null) {
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    @Override // defpackage.owd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ovx ovxVar, fcxy fcxyVar) {
        orr orrVar;
        boolean z = ovxVar instanceof ovw;
        if (z) {
            orrVar = orr.a;
        } else if (ovxVar instanceof ovu) {
            orrVar = orr.c;
        } else {
            if (!(ovxVar instanceof ovv)) {
                throw new fctg();
            }
            orrVar = orr.b;
        }
        int i = this.c;
        if (i == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            if (z) {
                int i2 = ((ovw) ovxVar).b;
                int i3 = i2 % 3 == 0 ? i2 / 3 : ovxVar.b;
                i = i3;
                this.c = i;
            }
        }
        return fdin.a(this.b, new org(this, new opp(orrVar, ovxVar.a(), ovxVar.b, i), ovxVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.owd
    public final boolean d() {
        return false;
    }
}
