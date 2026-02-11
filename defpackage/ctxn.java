/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 */
import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Optional;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class ctxn
extends fcyz
implements fdat {
    int a;
    final List b;
    final ctxr c;
    final aoer d;
    final String e;
    final Uri f;
    Object g;
    Object h;
    Object i;
    Object j;
    Object k;
    private Object l;

    public ctxn(fcxy fcxy2, List list, ctxr ctxr2, aoer aoer2, String string, Uri uri) {
        this.b = list;
        this.c = ctxr2;
        this.d = aoer2;
        this.e = string;
        this.f = uri;
        super(2, fcxy2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object b(Object var1_1) {
        block81: {
            block96: {
                block98: {
                    block97: {
                        block99: {
                            block91: {
                                block78: {
                                    block82: {
                                        block77: {
                                            block104: {
                                                block79: {
                                                    block84: {
                                                        block94: {
                                                            block80: {
                                                                block93: {
                                                                    block87: {
                                                                        block92: {
                                                                            block86: {
                                                                                block95: {
                                                                                    block101: {
                                                                                        block102: {
                                                                                            block100: {
                                                                                                var23_10 = fcyl.a;
                                                                                                switch (this.a) {
                                                                                                    default: {
                                                                                                        var7_11 = (Instant)this.i;
                                                                                                        var6_14 = (ctuu)this.h;
                                                                                                        var8_19 = (Conversation)this.g;
                                                                                                        var4_21 = (Closeable)this.l;
                                                                                                        break block99;
                                                                                                    }
                                                                                                    case 6: {
                                                                                                        var5_23 = (Closeable)this.i;
                                                                                                        var3_24 = (Instant)this.h;
                                                                                                        var7_11 = (fdce)this.g;
                                                                                                        var4_21 = (Closeable)this.l;
                                                                                                        try {
                                                                                                            fctl.b(var1_1);
                                                                                                            var6_14 = var1_1;
                                                                                                            var1_1 = var4_21;
                                                                                                            break block77;
                                                                                                        }
                                                                                                        catch (Throwable var3_25) {
                                                                                                            var1_1 = var4_21;
                                                                                                            break block78;
                                                                                                        }
                                                                                                    }
                                                                                                    case 5: {
                                                                                                        var6_14 = (fdce)this.h;
                                                                                                        var5_23 = (ekgb)this.g;
                                                                                                        var3_24 = var4_21 = (Closeable)this.l;
                                                                                                        fctl.b(var1_1);
                                                                                                        break block79;
                                                                                                    }
                                                                                                    case 4: {
                                                                                                        var17_38 = (fdce)this.k;
                                                                                                        var14_39 = (Closeable)this.j;
                                                                                                        var22_41 = (fdce)this.i;
                                                                                                        var15_42 = (fdce)this.h;
                                                                                                        var16_44 = (ekgb)this.g;
                                                                                                        var13_46 = (Closeable)this.l;
                                                                                                        var3_24 = var14_39;
                                                                                                        var4_21 = var13_46;
                                                                                                        var12_47 = var14_39;
                                                                                                        var9_48 = var15_42;
                                                                                                        var8_20 = var16_44;
                                                                                                        var6_14 = var13_46;
                                                                                                        var11_49 = var14_39;
                                                                                                        var10_50 = var15_42;
                                                                                                        var7_11 = var16_44;
                                                                                                        var5_23 = var13_46;
                                                                                                        fctl.b(var1_1);
                                                                                                        var7_11 = var16_44;
                                                                                                        var16_44 = var17_38;
                                                                                                        var17_38 = var1_1;
                                                                                                        var5_23 = var14_39;
                                                                                                        var6_14 = var15_42;
                                                                                                        var1_1 = var13_46;
                                                                                                        ** GOTO lbl335
                                                                                                    }
                                                                                                    case 3: {
                                                                                                        var17_38 = (fdce)this.j;
                                                                                                        var14_39 = (Closeable)this.i;
                                                                                                        var15_42 = (fdce)this.h;
                                                                                                        var16_44 = (ekgb)this.g;
                                                                                                        var13_46 = (Closeable)this.l;
                                                                                                        var3_24 = var14_39;
                                                                                                        var4_21 = var13_46;
                                                                                                        var12_47 = var14_39;
                                                                                                        var9_48 = var15_42;
                                                                                                        var8_20 = var16_44;
                                                                                                        var6_14 = var13_46;
                                                                                                        var11_49 = var14_39;
                                                                                                        var10_50 = var15_42;
                                                                                                        var7_11 = var16_44;
                                                                                                        var5_23 = var13_46;
                                                                                                        fctl.b(var1_1);
                                                                                                        var6_14 = var16_44;
                                                                                                        var16_44 = var17_38;
                                                                                                        var17_38 = var1_1;
                                                                                                        var1_1 = var14_39;
                                                                                                        var7_11 = var15_42;
                                                                                                        var5_23 = var13_46;
                                                                                                        ** GOTO lbl280
                                                                                                    }
                                                                                                    case 2: {
                                                                                                        var13_46 = (Closeable)this.i;
                                                                                                        var15_43 = (fdce)this.h;
                                                                                                        var16_45 = (ekgb)this.g;
                                                                                                        var14_40 = (Closeable)this.l;
                                                                                                        var3_24 = var13_46;
                                                                                                        var4_21 = var14_40;
                                                                                                        var12_47 = var13_46;
                                                                                                        var9_48 = var15_43;
                                                                                                        var8_20 = var16_45;
                                                                                                        var6_14 = var14_40;
                                                                                                        var11_49 = var13_46;
                                                                                                        var10_50 = var15_43;
                                                                                                        var7_11 = var16_45;
                                                                                                        var5_23 = var14_40;
                                                                                                        fctl.b(var1_1);
                                                                                                        var1_1 = var14_40;
                                                                                                        var7_11 = var16_45;
                                                                                                        var10_50 = var15_43;
                                                                                                        break block80;
                                                                                                    }
                                                                                                    case 1: {
                                                                                                        var6_14 = (List)this.k;
                                                                                                        var7_11 = (fdce)this.j;
                                                                                                        var8_20 = (fdce)this.i;
                                                                                                        var4_21 = (fdce)this.h;
                                                                                                        var3_24 = (ekgb)this.g;
                                                                                                        var5_23 = (Closeable)this.l;
                                                                                                        try {
                                                                                                            fctl.b(var1_1);
                                                                                                            var10_50 = var1_1;
                                                                                                            var1_1 = var3_24;
                                                                                                            break;
                                                                                                        }
                                                                                                        catch (Throwable var1_4) {
                                                                                                            var3_24 = var5_23;
                                                                                                            break block81;
                                                                                                        }
                                                                                                    }
                                                                                                    case 0: {
                                                                                                        fctl.b(var1_1);
                                                                                                        var1_1 = (fdjx)this.l;
                                                                                                        var3_24 = var6_14 = eiiy.h("ChatStarterImpl.startGroupChat");
                                                                                                        var1_1 = ctxr.a.h();
                                                                                                        var3_24 = var6_14;
                                                                                                        var1_1.X(eksq.a, "BugleContacts");
                                                                                                        var3_24 = var6_14;
                                                                                                        var4_21 = (ekrd)var1_1.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 146, "ChatStarterImpl.kt");
                                                                                                        var3_24 = var6_14;
                                                                                                        var1_1 = this.b;
                                                                                                        var3_24 = var6_14;
                                                                                                        var4_21.r("Starting a group chat, otherCount: %d", var1_1.size());
                                                                                                        var3_24 = var6_14;
                                                                                                        var3_24 = var6_14;
                                                                                                        var9_48 = new ArrayList(fcva.p((Iterable)var1_1, 10));
                                                                                                        var3_24 = var6_14;
                                                                                                        var1_1 = var1_1.iterator();
                                                                                                        while (true) {
                                                                                                            var3_24 = var6_14;
                                                                                                            if (!var1_1.hasNext()) break;
                                                                                                            var3_24 = var6_14;
                                                                                                            var4_21 = (alqm)var1_1.next();
                                                                                                            var3_24 = var6_14;
                                                                                                            var9_48.add(this.c.m.b((alqm)var4_21));
                                                                                                        }
                                                                                                        var3_24 = var6_14;
                                                                                                        var3_24 = var6_14;
                                                                                                        var4_21 = new ArrayList(fcva.p((Iterable)var9_48, 10));
                                                                                                        var3_24 = var6_14;
                                                                                                        var1_1 = var9_48.iterator();
                                                                                                        while (true) {
                                                                                                            var3_24 = var6_14;
                                                                                                            if (!var1_1.hasNext()) break;
                                                                                                            var3_24 = var6_14;
                                                                                                            var4_21.add(((ctxe)var1_1.next()).a);
                                                                                                        }
                                                                                                        var3_24 = var6_14;
                                                                                                        var1_1 = ekfv.a((Collection)var4_21);
                                                                                                        var3_24 = var6_14;
                                                                                                        var3_24 = var6_14;
                                                                                                        var4_21 = new fdce();
                                                                                                        var3_24 = var6_14;
                                                                                                        var3_24 = var6_14;
                                                                                                        var5_23 = new fdce();
                                                                                                        var3_24 = var6_14;
                                                                                                        if (!this.c.g.a()) ** GOTO lbl217
                                                                                                        var3_24 = var6_14;
                                                                                                        var7_11 = this.d;
                                                                                                        if (var7_11 == null) ** GOTO lbl208
                                                                                                        var3_24 = var6_14;
                                                                                                        if ((var7_11 = var7_11.f()) == null) ** GOTO lbl208
                                                                                                        var3_24 = var6_14;
                                                                                                        if ((var7_11 = var7_11.b()) == null) ** GOTO lbl208
                                                                                                        var3_24 = var6_14;
                                                                                                        this.l = var6_14;
                                                                                                        var3_24 = var6_14;
                                                                                                        this.g = var1_1;
                                                                                                        var3_24 = var6_14;
                                                                                                        this.h = var4_21;
                                                                                                        var3_24 = var6_14;
                                                                                                        this.i = var5_23;
                                                                                                        var3_24 = var6_14;
                                                                                                        this.j = var5_23;
                                                                                                        var3_24 = var6_14;
                                                                                                        this.k = var9_48;
                                                                                                        var3_24 = var6_14;
                                                                                                        this.a = 1;
                                                                                                        var3_24 = var6_14;
                                                                                                        var10_50 = fdxs.c((ListenableFuture)var7_11, this);
                                                                                                        if (var10_50 == var23_10) break block82;
                                                                                                        var8_20 = var5_23;
                                                                                                        var7_11 = var5_23;
                                                                                                        var5_23 = var6_14;
                                                                                                        var6_14 = var9_48;
                                                                                                    }
                                                                                                }
                                                                                                var3_24 = var5_23;
                                                                                                var9_48 = (aoio)var10_50;
                                                                                                if (var9_48 == null) break block100;
                                                                                                var3_24 = var5_23;
                                                                                                var2_51 = var9_48.a();
                                                                                                var9_48 = var7_11;
                                                                                                var7_11 = var8_20;
                                                                                                var8_20 = var6_14;
                                                                                                break block101;
                                                                                            }
                                                                                            var3_24 = var7_11;
                                                                                            var7_11 = var8_20;
                                                                                            break block102;
lbl208:
                                                                                            // 3 sources

                                                                                            var3_24 = var5_23;
                                                                                            var7_11 = var5_23;
                                                                                            var5_23 = var6_14;
                                                                                            var6_14 = var9_48;
                                                                                        }
                                                                                        var2_51 = false;
                                                                                        var9_48 = var3_24;
                                                                                        var8_20 = var6_14;
                                                                                        break block101;
lbl217:
                                                                                        // 1 sources

                                                                                        var8_20 = var9_48;
                                                                                        var2_51 = true;
                                                                                        var7_11 = var5_23;
                                                                                        var9_48 = var5_23;
                                                                                        var5_23 = var6_14;
                                                                                    }
                                                                                    var3_24 = var5_23;
                                                                                    var9_48.a = var2_51;
                                                                                    var3_24 = var5_23;
                                                                                    var6_14 = eiiy.h("ChatStarterImpl.rcsCapabilities");
                                                                                    try {
                                                                                        block88: {
                                                                                            block90: {
                                                                                                block89: {
                                                                                                    block103: {
                                                                                                        block83: {
                                                                                                            block85: {
                                                                                                                var3_24 = ctxr.a.h();
                                                                                                                var3_24.X(eksq.a, "BugleContacts");
                                                                                                                ((ekrd)var3_24.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 157, "ChatStarterImpl.kt")).q("Waiting for all get rcs capabilities async to finish");
                                                                                                                var9_48 = this.c;
                                                                                                                var2_51 = ((aqbo)var9_48.e.b()).a();
                                                                                                                if (!var2_51) break block83;
                                                                                                                try {
                                                                                                                    var3_24 = new ctxo((fdce)var4_21, (ctxr)var9_48, (fdce)var7_11, (List)var8_20, null);
                                                                                                                    this.l = var5_23;
                                                                                                                    this.g = var1_1;
                                                                                                                    this.h = var4_21;
                                                                                                                    this.i = var6_14;
                                                                                                                    this.j = null;
                                                                                                                    this.k = null;
                                                                                                                    this.a = 2;
                                                                                                                    var3_24 = fdna.a(10000L, (fdat)var3_24, this);
                                                                                                                    if (var3_24 == var23_10) break block82;
                                                                                                                    var3_24 = var1_1;
                                                                                                                    var7_11 = var6_14;
                                                                                                                    var6_14 = var4_21;
                                                                                                                    var1_1 = var5_23;
                                                                                                                    var4_21 = var3_24;
                                                                                                                    break block84;
                                                                                                                }
                                                                                                                catch (Exception var3_26) {
                                                                                                                }
                                                                                                                catch (fdmx var3_27) {
                                                                                                                    break block85;
                                                                                                                }
                                                                                                                var7_11 = var1_1;
                                                                                                                break block86;
                                                                                                            }
                                                                                                            var7_11 = var1_1;
                                                                                                            break block87;
                                                                                                        }
                                                                                                        var3_24 = var1_1;
                                                                                                        if (!var9_48.i.a()) break block88;
                                                                                                        if (!var7_11.a) break block89;
                                                                                                        this.l = var5_23;
                                                                                                        this.g = var3_24;
                                                                                                        this.h = var4_21;
                                                                                                        this.i = var6_14;
                                                                                                        this.j = var4_21;
                                                                                                        this.k = null;
                                                                                                        this.a = 3;
                                                                                                        var17_38 = var9_48.d((List)var8_20, this);
                                                                                                        if (var17_38 == var23_10) break block82;
                                                                                                        var1_1 = var6_14;
                                                                                                        var7_11 = var4_21;
                                                                                                        var16_44 = var4_21;
                                                                                                        var6_14 = var3_24;
lbl280:
                                                                                                        // 2 sources

                                                                                                        var3_24 = var1_1;
                                                                                                        var4_21 = var5_23;
                                                                                                        var13_46 = var1_1;
                                                                                                        var15_42 = var6_14;
                                                                                                        var10_50 = var7_11;
                                                                                                        var9_48 = var5_23;
                                                                                                        var12_47 = var1_1;
                                                                                                        var14_39 = var6_14;
                                                                                                        var11_49 = var7_11;
                                                                                                        var8_20 = var5_23;
                                                                                                        var2_51 = (Boolean)var17_38;
                                                                                                        if (!var2_51) break block103;
                                                                                                        var3_24 = var6_14;
                                                                                                        var4_21 = var1_1;
                                                                                                        ** GOTO lbl408
                                                                                                    }
                                                                                                    var3_24 = var6_14;
                                                                                                    var4_21 = var7_11;
                                                                                                    var6_14 = var1_1;
                                                                                                    var1_1 = var16_44;
                                                                                                    break block90;
                                                                                                }
                                                                                                var1_1 = var4_21;
                                                                                            }
                                                                                            var17_38 = var5_23;
                                                                                            var18_52 = var1_1;
                                                                                            var19_53 = var4_21;
                                                                                            var20_54 = var3_24;
                                                                                            var21_55 = var6_14;
                                                                                            ** GOTO lbl-1000
                                                                                        }
                                                                                        var9_48 = new ArrayList(fcva.p((Iterable)var8_20, 10));
                                                                                        var8_20 = var8_20.iterator();
                                                                                        while (var8_20.hasNext()) {
                                                                                            var9_48.add(auvw.e(((ctxe)var8_20.next()).b));
                                                                                        }
                                                                                        this.l = var5_23;
                                                                                        this.g = var3_24;
                                                                                        this.h = var4_21;
                                                                                        this.i = var7_11;
                                                                                        this.j = var6_14;
                                                                                        this.k = var4_21;
                                                                                        this.a = 4;
                                                                                        var17_38 = fdii.a((Collection)var9_48, this);
                                                                                        if (var17_38 == var23_10) break block82;
                                                                                        var8_20 = var6_14;
                                                                                        var1_1 = var5_23;
                                                                                        var6_14 = var4_21;
                                                                                        var16_44 = var4_21;
                                                                                        var22_41 = var7_11;
                                                                                        var7_11 = var3_24;
                                                                                        var5_23 = var8_20;
lbl335:
                                                                                        // 2 sources

                                                                                        var3_24 = var5_23;
                                                                                        var4_21 = var1_1;
                                                                                        var13_46 = var5_23;
                                                                                        var15_42 = var7_11;
                                                                                        var10_50 = var6_14;
                                                                                        var9_48 = var1_1;
                                                                                        var12_47 = var5_23;
                                                                                        var14_39 = var7_11;
                                                                                        var11_49 = var6_14;
                                                                                        var8_20 = var1_1;
                                                                                        try {
                                                                                            ** try [egrp 17[TRYBLOCK] [77, 76 : 1824->2057)] { 
lbl347:
                                                                                            // 1 sources

                                                                                            ** GOTO lbl-1000
                                                                                        }
                                                                                        catch (Throwable var1_3) {
                                                                                            var5_23 = var4_21;
                                                                                            var4_21 = var3_24;
                                                                                            break block91;
                                                                                        }
                                                                                        catch (Exception var7_12) {
                                                                                            var5_23 = var12_47;
                                                                                            var10_50 = var9_48;
                                                                                            var1_1 = var6_14;
                                                                                            break block92;
                                                                                        }
                                                                                        catch (fdmx var6_15) {
                                                                                            var1_1 = var11_49;
                                                                                            break block93;
                                                                                        }
lbl-1000:
                                                                                        // 1 sources

                                                                                        {
                                                                                            var24_56 = (List)var17_38;
                                                                                            var3_24 = var5_23;
                                                                                            var4_21 = var1_1;
                                                                                            var13_46 = var5_23;
                                                                                            var15_42 = var7_11;
                                                                                            var10_50 = var6_14;
                                                                                            var9_48 = var1_1;
                                                                                            var12_47 = var5_23;
                                                                                            var14_39 = var7_11;
                                                                                            var11_49 = var6_14;
                                                                                            var8_20 = var1_1;
                                                                                            ctxg.b(var24_56);
                                                                                            var3_24 = var5_23;
                                                                                            var4_21 = var1_1;
                                                                                            var21_55 = var5_23;
                                                                                            var20_54 = var7_11;
                                                                                            var19_53 = var6_14;
                                                                                            var18_52 = var16_44;
                                                                                            var17_38 = var1_1;
                                                                                            var13_46 = var5_23;
                                                                                            var15_42 = var7_11;
                                                                                            var10_50 = var6_14;
                                                                                            var9_48 = var1_1;
                                                                                            var12_47 = var5_23;
                                                                                            var14_39 = var7_11;
                                                                                            var11_49 = var6_14;
                                                                                            var8_20 = var1_1;
                                                                                            if (!var22_41.a) ** GOTO lbl-1000
                                                                                            var3_24 = var5_23;
                                                                                            var4_21 = var1_1;
                                                                                            var21_55 = var5_23;
                                                                                            var20_54 = var7_11;
                                                                                            var19_53 = var6_14;
                                                                                            var18_52 = var16_44;
                                                                                            var17_38 = var1_1;
                                                                                            var13_46 = var5_23;
                                                                                            var15_42 = var7_11;
                                                                                            var10_50 = var6_14;
                                                                                            var9_48 = var1_1;
                                                                                            var12_47 = var5_23;
                                                                                            var14_39 = var7_11;
                                                                                            var11_49 = var6_14;
                                                                                            var8_20 = var1_1;
                                                                                            if (ctxg.a(var24_56)) {
                                                                                                var4_21 = var5_23;
                                                                                                var3_24 = var7_11;
                                                                                                var7_11 = var6_14;
                                                                                                var5_23 = var1_1;
lbl408:
                                                                                                // 2 sources

                                                                                                var2_51 = true;
                                                                                                var1_1 = var4_21;
                                                                                                var6_14 = var3_24;
                                                                                            } else lbl-1000:
                                                                                            // 3 sources

                                                                                            {
                                                                                                var2_51 = false;
                                                                                                var1_1 = var21_55;
                                                                                                var6_14 = var20_54;
                                                                                                var7_11 = var19_53;
                                                                                                var16_44 = var18_52;
                                                                                                var5_23 = var17_38;
                                                                                            }
                                                                                            var3_24 = var1_1;
                                                                                            var4_21 = var5_23;
                                                                                            var13_46 = var1_1;
                                                                                            var15_42 = var6_14;
                                                                                            var10_50 = var7_11;
                                                                                            var9_48 = var5_23;
                                                                                            var12_47 = var1_1;
                                                                                            var14_39 = var6_14;
                                                                                            var11_49 = var7_11;
                                                                                            var8_20 = var5_23;
                                                                                            var16_44.a = var2_51;
                                                                                            var4_21 = var6_14;
                                                                                            var6_14 = var7_11;
                                                                                            break block94;
                                                                                        }
lbl432:
                                                                                        // 2 sources

                                                                                        catch (Exception var7_13) {}
                                                                                        var8_20 = var15_42;
                                                                                        var5_23 = var13_46;
                                                                                        var1_1 = var9_48;
                                                                                        break block92;
lbl437:
                                                                                        // 2 sources

                                                                                        catch (fdmx var6_16) {}
                                                                                        var7_11 = var14_39;
                                                                                        var1_1 = var12_47;
                                                                                        var10_50 = var11_49;
                                                                                        var5_23 = var8_20;
                                                                                        break block93;
                                                                                        catch (Throwable var1_6) {
                                                                                            break block95;
                                                                                        }
                                                                                        catch (Exception var3_30) {
                                                                                            break block86;
                                                                                        }
                                                                                        catch (fdmx var3_31) {
                                                                                            break block87;
                                                                                        }
                                                                                        catch (Exception var3_32) {
                                                                                            var7_11 = var1_1;
                                                                                            break block86;
                                                                                        }
                                                                                        catch (fdmx var3_33) {
                                                                                            var7_11 = var1_1;
                                                                                            break block87;
                                                                                        }
                                                                                    }
                                                                                    catch (Throwable var1_7) {
                                                                                        // empty catch block
                                                                                    }
                                                                                }
                                                                                var4_21 = var6_14;
                                                                                break block91;
                                                                                catch (Exception var3_34) {
                                                                                    var7_11 = var1_1;
                                                                                }
                                                                            }
                                                                            var8_20 = var1_1;
                                                                            var1_1 = var5_23;
                                                                            var10_50 = var4_21;
                                                                            var5_23 = var6_14;
                                                                            var7_11 = var3_24;
                                                                        }
                                                                        var3_24 = var5_23;
                                                                        var4_21 = var1_1;
                                                                        var6_14 = ctxr.a.j();
                                                                        var3_24 = var5_23;
                                                                        var4_21 = var1_1;
                                                                        var6_14.X(eksq.a, "BugleContacts");
                                                                        var3_24 = var5_23;
                                                                        var4_21 = var1_1;
                                                                        ((ekrd)((ekrd)var6_14).g((Throwable)var7_11).h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 193, "ChatStarterImpl.kt")).q("Fetching RCS capabilities for the recipients failed, proceeding to group creation. This will probably result in an MMS group.");
                                                                        var13_46 = var5_23;
                                                                        var7_11 = var8_20;
                                                                        break block80;
                                                                        catch (fdmx var3_35) {
                                                                            var7_11 = var1_1;
                                                                        }
                                                                    }
                                                                    var7_11 = var1_1;
                                                                    var1_1 = var6_14;
                                                                    var10_50 = var4_21;
                                                                    var6_14 = var3_24;
                                                                }
                                                                var3_24 = var1_1;
                                                                var4_21 = var5_23;
                                                                var8_20 = ctxr.a.j();
                                                                var3_24 = var1_1;
                                                                var4_21 = var5_23;
                                                                var8_20.X(eksq.a, "BugleContacts");
                                                                var3_24 = var1_1;
                                                                var4_21 = var5_23;
                                                                ((ekrd)((ekrd)var8_20).g((Throwable)var6_14).h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 185, "ChatStarterImpl.kt")).q("Fetching RCS capabilities for the recipients timed out.proceeding to group creation. This will probably result in an MMS group.");
                                                                var13_46 = var1_1;
                                                                var1_1 = var5_23;
                                                            }
                                                            var6_14 = var10_50;
                                                            var4_21 = var7_11;
                                                            var5_23 = var1_1;
                                                            var1_1 = var13_46;
                                                        }
                                                        var7_11 = var1_1;
                                                        var1_1 = var5_23;
                                                    }
                                                    var3_24 = var1_1;
                                                    fczl.a((Closeable)var7_11, null);
                                                    var3_24 = var1_1;
                                                    if (!var6_14.a) ** GOTO lbl582
                                                    var3_24 = var1_1;
                                                    var7_11 = (ajln)this.c.c.b();
                                                    var3_24 = var1_1;
                                                    var3_24 = var1_1;
                                                    var8_20 = Optional.ofNullable(this.e);
                                                    var3_24 = var1_1;
                                                    var3_24 = var1_1;
                                                    var9_48 = new Integer(1);
                                                    var3_24 = var1_1;
                                                    var5_23 = new akzk((ekgb)var4_21, null, (Optional)var8_20, 1, true, (Integer)var9_48, true, false, 130);
                                                    var3_24 = var1_1;
                                                    var5_23 = var7_11.h((akzk)var5_23);
                                                    var3_24 = var1_1;
                                                    var5_23.getClass();
                                                    var3_24 = var1_1;
                                                    this.l = var1_1;
                                                    var3_24 = var1_1;
                                                    this.g = var4_21;
                                                    var3_24 = var1_1;
                                                    this.h = var6_14;
                                                    var3_24 = var1_1;
                                                    this.i = null;
                                                    var3_24 = var1_1;
                                                    this.j = null;
                                                    var3_24 = var1_1;
                                                    this.k = null;
                                                    var3_24 = var1_1;
                                                    this.a = 5;
                                                    var3_24 = var1_1;
                                                    var7_11 = fdxs.c((ListenableFuture)var5_23, this);
                                                    if (var7_11 == var23_10) break block82;
                                                    var5_23 = var4_21;
                                                    var4_21 = var1_1;
                                                    var1_1 = var7_11;
                                                }
                                                var3_24 = var4_21;
                                                var8_20 = (ekgb)var1_1;
                                                var3_24 = var4_21;
                                                var8_20.getClass();
                                                var3_24 = var4_21;
                                                var1_1 = var4_21;
                                                var7_11 = var5_23;
                                                if (!var8_20.isEmpty()) {
                                                    var3_24 = var4_21;
                                                    var1_1 = ctxr.a.h();
                                                    var3_24 = var4_21;
                                                    var1_1.X(eksq.a, "BugleContacts");
                                                    var3_24 = var4_21;
                                                    ((ekrd)var1_1.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 217, "ChatStarterImpl.kt")).q("Found the legacy group conversation with same participants and name");
                                                    var3_24 = var4_21;
                                                    var1_1 = this.c;
                                                    var3_24 = var4_21;
                                                    if (var1_1.k.a()) {
                                                        var3_24 = var4_21;
                                                        var1_1.j.b(false);
                                                    }
                                                    var3_24 = var4_21;
                                                    var5_23 = fcva.N((List)var8_20);
                                                    var3_24 = var4_21;
                                                    var5_23.getClass();
                                                    var3_24 = var4_21;
                                                    var1_1.h((ConversationId)var5_23);
                                                    var1_1 = var4_21;
                                                    break block96;
                                                }
                                                break block104;
lbl582:
                                                // 1 sources

                                                var7_11 = var4_21;
                                            }
                                            var3_24 = var1_1;
                                            var9_48 = this.c;
                                            var3_24 = var1_1;
                                            if (!var9_48.h.a()) ** GOTO lbl601
                                            var3_24 = var1_1;
                                            if (var6_14.a) {
                                                var3_24 = var1_1;
                                                var4_21 = this.f;
                                            } else {
                                                var3_24 = var1_1;
                                                if (this.f != null) {
                                                    var3_24 = var1_1;
                                                    var4_21 = ctxr.a.j();
                                                    var3_24 = var1_1;
                                                    var4_21.X(eksq.a, "BugleContacts");
                                                    var3_24 = var1_1;
                                                    ((ekrd)var4_21.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 236, "ChatStarterImpl.kt")).q("Discarding the group icon for non-RCS group");
                                                }
lbl601:
                                                // 4 sources

                                                var4_21 = null;
                                            }
                                            var3_24 = var1_1;
                                            var8_20 = var9_48.l.f();
                                            var3_24 = var1_1;
                                            var5_23 = eiiy.h("ChatStarterImpl.getOrCreateConversation");
                                            var3_24 = ctxr.a.h();
                                            var3_24.X(eksq.a, "BugleContacts");
                                            ((ekrd)var3_24.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startGroupChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 245, "ChatStarterImpl.kt")).q("Creating the group conversation");
                                            var3_24 = ((ajln)var9_48.c.b()).p(Optional.ofNullable(this.d), (ekgb)var7_11, this.e, (Uri)var4_21);
                                            var3_24.getClass();
                                            this.l = var1_1;
                                            this.g = var6_14;
                                            this.h = var8_20;
                                            this.i = var5_23;
                                            this.j = null;
                                            this.k = null;
                                            this.a = 6;
                                            var4_21 = fdxs.c((ListenableFuture)var3_24, this);
                                            if (var4_21 == var23_10) break block82;
                                            var3_24 = var8_20;
                                            var7_11 = var6_14;
                                            var6_14 = var4_21;
                                        }
                                        var6_14 = (Conversation)var6_14;
                                        var4_21 = var1_1;
                                        fczl.a((Closeable)var5_23, null);
                                        var4_21 = var1_1;
                                        var5_23 = this.c;
                                        var4_21 = var1_1;
                                        if (var5_23.k.a()) {
                                            var4_21 = var1_1;
                                            if (var7_11.a) {
                                                var4_21 = var1_1;
                                                var5_23.j.b(true);
                                            } else {
                                                var4_21 = var1_1;
                                                var5_23 = var5_23.j;
                                                var4_21 = var1_1;
                                                var6_14.getClass();
                                                var4_21 = var1_1;
                                                var7_11 = ((BugleConversation)var6_14).n().b();
                                                var4_21 = var1_1;
                                                var7_11.getClass();
                                                var4_21 = var1_1;
                                                this.l = var1_1;
                                                var4_21 = var1_1;
                                                this.g = var6_14;
                                                var4_21 = var1_1;
                                                this.h = var5_23;
                                                var4_21 = var1_1;
                                                this.i = var3_24;
                                                var4_21 = var1_1;
                                                this.a = 7;
                                                var4_21 = var1_1;
                                                var8_20 = fdxs.c((ListenableFuture)var7_11, this);
                                                if (var8_20 == var23_10) break block82;
                                                var7_11 = var3_24;
                                                var4_21 = var6_14;
                                                var6_14 = var5_23;
                                                var5_23 = var8_20;
                                                break block97;
                                            }
                                        }
                                        var4_21 = var6_14;
                                        break block98;
                                        {
                                            catch (Throwable var1_8) {
                                                var3_24 = var4_21;
                                                break block81;
                                            }
                                        }
                                        catch (Throwable var3_36) {}
                                        break block78;
                                    }
                                    return var23_10;
                                    catch (Throwable var3_37) {}
                                }
                                try {
                                    throw var3_24;
                                }
                                catch (Throwable var6_17) {
                                    var4_21 = var1_1;
                                    fczl.a((Closeable)var5_23, (Throwable)var3_24);
                                    var4_21 = var1_1;
                                    throw var6_17;
                                }
                            }
                            try {
                                throw var1_1;
                            }
                            catch (Throwable var6_18) {
                                var3_24 = var5_23;
                                try {
                                    fczl.a((Closeable)var4_21, (Throwable)var1_1);
                                    var3_24 = var5_23;
                                    throw var6_18;
                                }
                                catch (Throwable var1_2) {}
                            }
                            break block81;
                        }
                        var3_24 = var4_21;
                        fctl.b(var1_1);
                        var5_23 = var1_1;
                        var3_24 = var8_19;
                        var1_1 = var4_21;
                        var4_21 = var3_24;
                    }
                    var3_24 = var1_1;
                    var2_51 = var7_11.compareTo(((ajts)var5_23).K()) <= 0;
                    var3_24 = var1_1;
                    ufx.d(var6_14.b, 18, 0, var6_14.f, 3, var2_51, 10);
                }
                var3_24 = var1_1;
                this.c.h(var4_21.d());
            }
            fczl.a((Closeable)var1_1, null);
            return fctx.a;
        }
        try {
            throw var1_9;
        }
        catch (Throwable var4_22) {
            fczl.a((Closeable)var3_24, (Throwable)var1_9);
            throw var4_22;
        }
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new ctxn(fcxy2, this.b, this.c, this.d, this.e, this.f);
        ((ctxn)fcxy2).l = object;
        return fcxy2;
    }
}
