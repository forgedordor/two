/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  eoqg
 */
import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.Set;
import java.util.concurrent.Executor;

public final class bbfg {
    public static final eksp a = eksp.c("BugleShareRecentImage");
    public final Context b;
    public final fcsu c;
    public final bbfj d;
    public final Object e;
    public boolean f = false;
    private final eosc g;
    private final eoqr h = new eoqr();

    public bbfg(Context context, fcsu fcsu2, eosc eosc2, bbfj bbfj2) {
        this.e = new Object();
        this.b = context;
        this.c = fcsu2;
        this.g = eosc2;
        this.d = bbfj2;
    }

    /*
     * WARNING - void declaration
     */
    public final void a(ConversationIdType conversationIdType, String string, long l, Set set) {
        block14: {
            if (!conversationIdType.b()) {
                Object object = this.e;
                synchronized (object) {
                    block13: {
                        boolean bl;
                        block12: {
                            block11: {
                                boolean bl2 = this.f;
                                if (bl2) break block11;
                                bl = true;
                                try {
                                    this.f = true;
                                    break block12;
                                }
                                catch (Throwable throwable) {
                                    break block13;
                                }
                            }
                            bl = false;
                        }
                        try {
                            // MONITOREXIT @DISABLED, blocks:[2, 4, 10] lbl15 : MonitorExitStatement: MONITOREXIT : var8_9
                            if (bl) {
                                eiju.g(this.h.a(eiid.l(new bbff(this, conversationIdType, string, l, set)), this.g)).k(auvh.b(), (Executor)eoqg.a);
                                return;
                            }
                            break block14;
                        }
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                    }
                    while (true) {
                        void var1_4;
                        try {}
                        catch (Throwable throwable) {
                            continue;
                        }
                        throw var1_4;
                    }
                }
            }
        }
    }
}
