package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ycd {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/LazyPagingScrollHelper");
    public final oxm a;
    public final hox b = new hpl(false, hsi.a);
    public final fctc c = fctd.a(new fdae() { // from class: ycb
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            cczi ccziVar = vcv.a;
            return (Boolean) vcv.f.e();
        }
    });
    private final ejy e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ycd(ejy ejyVar, oxm oxmVar) {
        this.e = ejyVar;
        this.a = oxmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0022 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) throws Throwable {
        ycc yccVar;
        if (fcxyVar instanceof ycc) {
            yccVar = (ycc) fcxyVar;
            int i2 = yccVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yccVar.d = i2 - Integer.MIN_VALUE;
            } else {
                yccVar = new ycc(this, fcxyVar);
            }
        }
        Object obj = yccVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = yccVar.d;
        try {
            try {
                if (i3 == 0) {
                    fctl.b(obj);
                    this.b.b(true);
                    this.a.f(i);
                    ejy ejyVar = this.e;
                    yccVar.a = i;
                    yccVar.d = 1;
                    Object objJ = ejyVar.j(i, 0, yccVar);
                    i = objJ;
                    if (objJ == fcylVar) {
                        return fcylVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = yccVar.a;
                    fctl.b(obj);
                    i = i4;
                }
            } catch (IndexOutOfBoundsException unused) {
                ((ekrd) d.j().h("com/google/android/apps/messaging/conversation2/messagelist/LazyPagingScrollHelper", "animateScrollToItem", 46, "PagedMessageListScrollHelper.kt")).r("Failed to scroll to item, invalid item index: %d", i);
            }
            this.b.b(false);
            return fctx.a;
        } catch (Throwable th) {
            this.b.b(false);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ycd)) {
            return false;
        }
        ycd ycdVar = (ycd) obj;
        return fdbq.f(this.e, ycdVar.e) && fdbq.f(this.a, ycdVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.e.hashCode() * 31) + this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LazyPagingScrollHelper(messageListState=" + this.e + ", lazyMessages=" + this.a + ")";
    }
}
