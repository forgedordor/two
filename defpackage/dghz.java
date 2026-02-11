package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dghz extends fcyz implements fdat {
    int a;
    final /* synthetic */ dgia b;
    Object c;
    Object d;
    int e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dghz(fcxy fcxyVar, dgia dgiaVar) {
        super(2, fcxyVar);
        this.b = dgiaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dghz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0075 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:? */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a A[LOOP:0: B:25:0x0078->B:26:0x007a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d A[LOOP:1: B:31:0x008b->B:32:0x008d, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ReentrantReadWriteLock.ReadLock lock;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLock;
        int i;
        Object obj2;
        List list;
        fcyl fcylVar = fcyl.a;
        int i2 = 0;
        if (this.a == 0) {
            fctl.b(obj);
            dgia dgiaVar = this.b;
            ReentrantReadWriteLock reentrantReadWriteLock = dgiaVar.e;
            lock = reentrantReadWriteLock.readLock();
            readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.unlock();
            }
            writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!dgiaVar.f.get()) {
                    List list2 = dgiaVar.g;
                    dghb dghbVar = (dghb) dgiaVar.c.b();
                    this.f = lock;
                    this.c = writeLock;
                    this.d = list2;
                    this.e = readHoldCount;
                    this.a = 1;
                    obj = dghbVar.a(this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    i = readHoldCount;
                    obj2 = writeLock;
                    list = list2;
                }
                while (i2 < readHoldCount) {
                    lock.lock();
                    i2++;
                }
                writeLock.unlock();
                return fctx.a;
            } catch (Throwable th) {
                th = th;
                i = readHoldCount;
                obj2 = writeLock;
                while (i2 < i) {
                }
                ((ReentrantReadWriteLock.WriteLock) obj2).unlock();
                throw th;
            }
        }
        i = this.e;
        Object obj3 = this.d;
        obj2 = this.c;
        lock = (ReentrantReadWriteLock.ReadLock) this.f;
        try {
            fctl.b(obj);
            list = obj3;
            obj2 = obj2;
        } catch (Throwable th2) {
            th = th2;
            while (i2 < i) {
                lock.lock();
                i2++;
            }
            ((ReentrantReadWriteLock.WriteLock) obj2).unlock();
            throw th;
        }
        list.addAll((Collection) obj);
        this.b.f.set(true);
        writeLock = obj2;
        readHoldCount = i;
        while (i2 < readHoldCount) {
        }
        writeLock.unlock();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dghz dghzVar = new dghz(fcxyVar, this.b);
        dghzVar.f = obj;
        return dghzVar;
    }
}
