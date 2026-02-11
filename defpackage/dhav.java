package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhav implements dgwo {
    final /* synthetic */ dhaw a;
    private int b = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhav(dhaw dhawVar) {
        this.a = dhawVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        r5 = ((defpackage.dhnp) r6).b;
        r6 = r3.g.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r6.hasNext() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        ((defpackage.dhay) r6.next()).f(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        defpackage.dhja.i(r7, "Error while invoking listener: %s", r7.getMessage());
     */
    @Override // defpackage.dgwo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(dgwm dgwmVar, String str, byte[] bArr) {
        dhja.c("Got notify for subscription: %s content-type={%s}", dgwmVar.b, str);
        if (bArr != null) {
            try {
                ebqo[] ebqoVarArrE = ebqo.e(bArr, str);
                for (int i = 0; i < ebqoVarArrE.length; i++) {
                    String str2 = ebqoVarArrE[i].b;
                    if ("application/rlmi+xml".equalsIgnoreCase(str2)) {
                        byte[] bArr2 = ebqoVarArrE[i].a;
                        dhja.c("handling subscription state change...", new Object[0]);
                        dhaw dhawVar = this.a;
                        dhnr dhnrVar = dhawVar.o;
                        if (dhnrVar == null) {
                            dhja.g("ImsSubscriptionListener invoked before PresenceService is initialized", new Object[0]);
                        } else {
                            for (Object obj : dhnrVar.a(new InputStreamReader(new ByteArrayInputStream(bArr2), "utf-8")).a()) {
                                if (obj instanceof dhnt) {
                                    dhnt dhntVar = (dhnt) obj;
                                    String str3 = dhntVar.a;
                                    Iterator it = dhntVar.b.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            if (next instanceof dhnp) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    dhja.q("Ignoring: %s for evaluation", obj);
                                }
                            }
                        }
                    } else if ("application/pidf+xml".equalsIgnoreCase(str2)) {
                        byte[] bArr3 = ebqoVarArrE[i].a;
                        dhja.c("handling presence notification", new Object[0]);
                        dhaw dhawVar2 = this.a;
                        dhme dhmeVar = dhawVar2.n;
                        if (dhmeVar == null) {
                            dhja.g("PresenceReader is null", new Object[0]);
                        } else {
                            dhmb dhmbVarA = dhmeVar.a(new ByteArrayInputStream(bArr3));
                            String str4 = dhmbVarA.a;
                            if (str4 != null) {
                                Iterator it2 = dhawVar2.g.iterator();
                                while (it2.hasNext()) {
                                    try {
                                        ((dhay) it2.next()).e(str4, dhmbVarA);
                                    } catch (Exception e) {
                                        dhja.i(e, "Error while invoking listener: %s", e.getMessage());
                                    }
                                }
                            }
                            if (this.b == 1) {
                                this.b = 2;
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                dhja.i(e2, "%s", e2.getMessage());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgwo
    public final void q(int i, String str) {
        this.a.i = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgwo
    public final void r(dhft dhftVar) {
        this.a.i = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgwo
    public final void u() {
        this.a.i = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgwo
    public final void v(dhft dhftVar) {
        dhja.g("Subscription terminated because of exception: %s", dhftVar.getMessage());
        this.a.i = null;
    }

    @Override // defpackage.dgwo
    public final void t() {
    }
}
