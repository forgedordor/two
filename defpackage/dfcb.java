package defpackage;

import android.database.Cursor;
import j$.util.Objects;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes4.dex */
abstract class dfcb implements Runnable {
    final /* synthetic */ dfcf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfcb(dfcf dfcfVar) {
        this.b = dfcfVar;
    }

    protected abstract int a();

    protected abstract Cursor b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void c() {
        this.b.j(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x018f, code lost:
    
        defpackage.dhja.o("Finished discovery", new java.lang.Object[0]);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        Cursor cursorB;
        String simpleName = getClass().getSimpleName();
        dhja.o("%s has started", simpleName);
        c();
        dfcf dfcfVar = this.b;
        dfcfVar.j(3);
        if (dfcfVar.h()) {
            dfcfVar.o.set(0);
            int iA = a();
            dfcfVar.p = iA;
            if (iA == 0) {
                dhja.o("No contacts to be discovered.", new Object[0]);
            } else {
                if (!dfcfVar.e.w()) {
                    dhja.o("Performing first time discovery.", new Object[0]);
                }
                dhja.o("Have %d contact(s) to discover.", Integer.valueOf(dfcfVar.p));
                try {
                    cursorB = b();
                    if (cursorB != null) {
                        try {
                            if (cursorB.getCount() == 0) {
                                dhja.g("No numbers to be discovered after all?!", new Object[0]);
                                dhid.a(cursorB);
                                dhid.a(cursorB);
                            } else {
                                dhja.o("Starting discovery", new Object[0]);
                                if (Objects.isNull(dfcfVar.h)) {
                                    dhja.g("IMS module not configured or Capability service not registred", new Object[0]);
                                } else {
                                    dfcfVar.h.p(dfcfVar);
                                    while (cursorB.moveToNext() && !dfcfVar.i) {
                                        dfcfVar.q.set(cursorB.getLong(1));
                                        String string = cursorB.getString(0);
                                        if (!dfcfVar.i && dfcfVar.k != null) {
                                            Object obj = dfcfVar.m;
                                            synchronized (obj) {
                                                while (true) {
                                                    if (dfcfVar.n.size() < dfcf.a()) {
                                                        dfcfVar.n.put(string, Long.valueOf(dfcfVar.q.get()));
                                                        break;
                                                    }
                                                    try {
                                                        obj.wait();
                                                    } catch (InterruptedException unused) {
                                                    }
                                                    if (dfcfVar.i) {
                                                        dhja.q("Discovery cancelled. Not adding %s to the list of pending discoveries!", string);
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            dhja.q("Discovery cancelled. Not adding %s to the list of pending discoveries!", string);
                                        }
                                        int i = 0;
                                        while (true) {
                                            if (i >= 3) {
                                                dhja.g(" Failed all attempts to start discovery for number %s -> marking as unknown", dhiz.PHONE_NUMBER.c(string));
                                                dfcfVar.e(new dfce(dfcfVar, string));
                                                break;
                                            }
                                            if (dfcfVar.i) {
                                                break;
                                            }
                                            if (Objects.isNull(dfcfVar.h)) {
                                                dhja.g("IMS module not configured or Capability service not registred", new Object[0]);
                                            } else {
                                                try {
                                                    dfcfVar.h.t(string);
                                                    break;
                                                } catch (ebmn e) {
                                                    if (e instanceof eblb) {
                                                        dfcfVar.e(new dfcc(dfcfVar, string));
                                                        break;
                                                    }
                                                    dhja.q("Attempt to start discovery for %s failed due to: %s", dhiz.PHONE_NUMBER.c(string), e.getMessage());
                                                }
                                            }
                                            try {
                                                Thread.sleep(5000L);
                                            } catch (InterruptedException unused2) {
                                            }
                                            if (!dfcfVar.h()) {
                                                dhja.o("Registration lost, aborting contacts discovery.", new Object[0]);
                                                dfcfVar.i = true;
                                            }
                                            i++;
                                        }
                                    }
                                    dhid.a(cursorB);
                                    if (dfcfVar.i) {
                                        dhja.o("Finished discovery early - closedown", new Object[0]);
                                    } else {
                                        dfcfVar.q.incrementAndGet();
                                        while (true) {
                                            if (dfcfVar.p <= dfcfVar.o.get()) {
                                                break;
                                            }
                                            if (dfcfVar.i) {
                                                dhja.c("IMS contacts discovery has been cancelled. No need to wait for it to finish.", new Object[0]);
                                                break;
                                            } else {
                                                try {
                                                    Object obj2 = dfcfVar.m;
                                                    synchronized (obj2) {
                                                        obj2.wait();
                                                    }
                                                } catch (InterruptedException unused3) {
                                                }
                                            }
                                        }
                                    }
                                    dfcfVar.g();
                                    if (Objects.isNull(dfcfVar.h)) {
                                        dhja.g("IMS module not configured or Capability service not registred", new Object[0]);
                                    } else {
                                        dfcfVar.h.g.remove(dfcfVar);
                                        if (!dfcfVar.i) {
                                            HashMap map = dfcfVar.n;
                                            if (!map.isEmpty()) {
                                                dhja.g("Expected not to have pending discovery candidates but have: %d", Integer.valueOf(map.size()));
                                            }
                                            AtomicInteger atomicInteger = dfcfVar.o;
                                            if (atomicInteger.get() == dfcfVar.p) {
                                                dfcfVar.e.q(true);
                                            } else {
                                                dhja.g("Expected correct contact discovery count but have (%d/%d)", Integer.valueOf(atomicInteger.get()), Integer.valueOf(dfcfVar.p));
                                            }
                                        }
                                        dfcfVar.n.clear();
                                        dfcfVar.o.set(0);
                                        dfcfVar.p = 0;
                                        dfcfVar.q.set(0L);
                                    }
                                }
                                dhid.a(cursorB);
                            }
                        } catch (Throwable th) {
                            th = th;
                            dhid.a(cursorB);
                            throw th;
                        }
                    } else {
                        dhja.g("No numbers to be discovered after all?!", new Object[0]);
                        dhid.a(cursorB);
                        dhid.a(cursorB);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursorB = null;
                }
            }
        } else {
            dhja.o("Not registered to IMS, not performing discovery.", new Object[0]);
        }
        dfcf dfcfVar2 = this.b;
        dfcfVar2.d();
        dfcfVar2.j(1);
        dhja.o("%s has finished", simpleName);
    }
}
