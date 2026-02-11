package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnoc implements cnlo {
    private final Optional A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final fcsu H;
    private final apsl I;
    private final fcsu J;
    public final cogw c;
    public final eosc d;
    public final fcsu e;
    public final fcsu f;
    private final Context h;
    private final dqsn i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final cmqj n;
    private final bveg o;
    private final bahv p;
    private final bywf q;
    private final cmfo r;
    private final fcsu s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;
    private final fcsu z;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync");
    private static final cczi g = cdag.e(cdag.b, "reverse_telephony_sync__max_retries", 30);
    public static final cczi b = cdag.e(cdag.b, "reverse_telephony_sync__max_number_of_entries_in_start_times_history", 10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnoc(Context context, dqsn dqsnVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cmqj cmqjVar, bveg bvegVar, bahv bahvVar, bywf bywfVar, cmgk cmgkVar, cogw cogwVar, eosc eoscVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, Optional optional, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, apsl apslVar, fcsu fcsuVar22) {
        this.h = context;
        this.i = dqsnVar;
        this.j = fcsuVar;
        this.k = fcsuVar2;
        this.l = fcsuVar3;
        this.m = fcsuVar4;
        this.n = cmqjVar;
        this.o = bvegVar;
        this.p = bahvVar;
        this.q = bywfVar;
        this.c = cogwVar;
        this.d = eoscVar;
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.REVERSE_TELEPHONY_SYNC_STATE);
        cmggVarC.f(cnoh.a);
        this.r = cmgkVar.a(cmggVarC.a());
        this.s = fcsuVar5;
        this.t = fcsuVar6;
        this.u = fcsuVar7;
        this.v = fcsuVar8;
        this.w = fcsuVar9;
        this.x = fcsuVar10;
        this.y = fcsuVar11;
        this.e = fcsuVar12;
        this.z = fcsuVar13;
        this.A = optional;
        this.B = fcsuVar14;
        this.C = fcsuVar15;
        this.D = fcsuVar16;
        this.E = fcsuVar17;
        this.F = fcsuVar18;
        this.G = fcsuVar19;
        this.H = fcsuVar20;
        this.f = fcsuVar21;
        this.I = apslVar;
        this.J = fcsuVar22;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final MessageCoreData e(final brap brapVar) {
        MessageCoreData messageCoreDataA = this.o.a();
        messageCoreDataA.bY((MessagesTable.BindData) brapVar.cQ());
        bsje bsjeVarC = PartsTable.c();
        bsjeVarC.A("getMessageCoreData");
        bsjeVarC.h(new Function() { // from class: cnmk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsjl bsjlVar = (bsjl) obj;
                ekrg ekrgVar = cnoc.a;
                bsjlVar.n(brapVar.q());
                return bsjlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        ekgb ekgbVarZ = bsjeVarC.b().z();
        int size = ekgbVarZ.size();
        for (int i = 0; i < size; i++) {
            messageCoreDataA.aM(this.p.e((PartsTable.BindData) ekgbVarZ.get(i)));
        }
        return messageCoreDataA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static evqs f(UUID uuid) {
        return evqs.x(ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        Intent intentRegisterReceiver = this.h.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            throw new cnpe("Unable to get device charging state because battery status intent of the device is null.");
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        if (intExtra != 2 && intExtra != 5) {
            throw new cnpe("Device is not charging.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(final Function function, final BiFunction biFunction) {
        this.r.m(new ejvr() { // from class: cnnz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cnoh cnohVar = (cnoh) obj;
                ekrg ekrgVar = cnoc.a;
                cnoe cnoeVar = (cnoe) cnohVar.toBuilder();
                cnog cnogVar = cnog.a;
                cnof cnofVar = (cnof) cnogVar.createBuilder();
                cnog cnogVar2 = cnohVar.c;
                if (cnogVar2 != null) {
                    cnogVar = cnogVar2;
                }
                cnoeVar.a((cnog) ((cnof) biFunction.apply(cnofVar, Integer.valueOf(((Integer) function.apply(cnogVar)).intValue() + 1))).build());
                return (cnoh) cnoeVar.build();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        h(new Function() { // from class: cnoa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((cnog) obj).e);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new BiFunction() { // from class: cnob
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ BiFunction andThen(Function function) {
                return BiFunction$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                cnof cnofVar = (cnof) obj;
                int iIntValue = ((Integer) obj2).intValue();
                cnofVar.copyOnWrite();
                cnog cnogVar = (cnog) cnofVar.instance;
                cnog cnogVar2 = cnog.a;
                cnogVar.e = iIntValue;
                return cnofVar;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void j(final brap brapVar) {
        String[] strArr = MessagesTable.a;
        brdu brduVar = new brdu();
        brduVar.ap("markMessageAsDone");
        brduVar.g(false);
        brduVar.X(new Function() { // from class: cnnw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                ekrg ekrgVar = cnoc.a;
                brecVar.p(brapVar.q());
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brduVar.b().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRestore");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "resetDataStoreStatus", 530, "ReverseTelephonySync.java")).q("Resetting in progress state");
        this.r.m(new ejvr() { // from class: cnmv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekrg ekrgVar = cnoc.a;
                cnoe cnoeVar = (cnoe) ((cnoh) obj).toBuilder();
                cnof cnofVar = (cnof) cnog.a.createBuilder();
                cnofVar.copyOnWrite();
                ((cnog) cnofVar.instance).b = false;
                cnog cnogVar = (cnog) cnofVar.build();
                cnoeVar.copyOnWrite();
                cnoh cnohVar = (cnoh) cnoeVar.instance;
                cnogVar.getClass();
                cnohVar.c = cnogVar;
                cnohVar.b |= 1;
                return (cnoh) cnoeVar.build();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRestore");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "resumeForwardSync", 408, "ReverseTelephonySync.java")).q("Reverse Telephony Sync complete. Resuming forward sync.");
        eijx.h(new eooy() { // from class: cnmp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                cobl coblVar = (cobl) this.a.f.b();
                return auvw.a(ejaa.a(coblVar.e, coblVar.f, new cobk(coblVar, null)));
            }
        }, this.d).k(auvh.b(), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int m(MessageCoreData messageCoreData, int i) {
        axcy axcyVarE = ((bbdl) this.x.b()).e(messageCoreData.v());
        if (axcyVarE == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleRestore");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "getSubId", 1312, "ReverseTelephonySync.java")).D("Self id was not found. messageData.getSelfId: %s, MessageId: %s", messageCoreData.v(), messageCoreData.C());
            return ((crny) this.v.b()).c();
        }
        int iE = axcyVarE.e();
        if (i != 2 || iE <= 1073745920) {
            return iE;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRestore");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.V(10, TimeUnit.SECONDS);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "getSubId", 1329, "ReverseTelephonySync.java")).q("D2D message detected. Returning DEFAULT_SUB_ID for Reverse Sync");
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v10, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final void n(ellg ellgVar, int i, Optional optional) {
        try {
            cnoh cnohVar = (cnoh) this.r.l();
            cnog cnogVar = cnohVar.c;
            if (cnogVar == null) {
                cnogVar = cnog.a;
            }
            emgp emgpVar = (emgp) emgq.a.createBuilder();
            emgpVar.copyOnWrite();
            emgq emgqVar = (emgq) emgpVar.instance;
            emgqVar.k = i - 1;
            emgqVar.b |= 256;
            evrj evrjVarD = evwy.d(this.c.f().toEpochMilli() - evxc.a((evvp) cnohVar.d.get(cnohVar.d.size() - 1)));
            emgpVar.copyOnWrite();
            emgq emgqVar2 = (emgq) emgpVar.instance;
            evrjVarD.getClass();
            emgqVar2.c = evrjVarD;
            emgqVar2.b |= 1;
            int iA = cnma.a(cnogVar.f);
            emgpVar.copyOnWrite();
            emgq emgqVar3 = (emgq) emgpVar.instance;
            emgqVar3.f = iA - 1;
            emgqVar3.b |= 8;
            int iA2 = cnma.a(cnogVar.e);
            emgpVar.copyOnWrite();
            emgq emgqVar4 = (emgq) emgpVar.instance;
            emgqVar4.g = iA2 - 1;
            emgqVar4.b |= 16;
            int iA3 = cnma.a(cnogVar.d);
            emgpVar.copyOnWrite();
            emgq emgqVar5 = (emgq) emgpVar.instance;
            emgqVar5.h = iA3 - 1;
            emgqVar5.b |= 32;
            int iA4 = cnma.a(cnogVar.g);
            emgpVar.copyOnWrite();
            emgq emgqVar6 = (emgq) emgpVar.instance;
            emgqVar6.e = iA4 - 1;
            emgqVar6.b |= 4;
            int iA5 = cnma.a(cnogVar.h);
            emgpVar.copyOnWrite();
            emgq emgqVar7 = (emgq) emgpVar.instance;
            emgqVar7.d = iA5 - 1;
            emgqVar7.b |= 2;
            int i2 = cnogVar.c;
            emgpVar.copyOnWrite();
            emgq emgqVar8 = (emgq) emgpVar.instance;
            emgqVar8.b |= 64;
            emgqVar8.i = i2;
            int i3 = cnogVar.i;
            emgpVar.copyOnWrite();
            emgq emgqVar9 = (emgq) emgpVar.instance;
            emgqVar9.b |= 128;
            emgqVar9.j = i3;
            if (optional.isPresent()) {
                evqs evqsVarF = f((UUID) optional.get());
                emgpVar.copyOnWrite();
                emgq emgqVar10 = (emgq) emgpVar.instance;
                emgqVar10.b |= 512;
                emgqVar10.l = evqsVarF;
            }
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            emgq emgqVar11 = (emgq) emgpVar.build();
            ellh ellhVar2 = ellh.a;
            emgqVar11.getClass();
            ellhVar.au = emgqVar11;
            ellhVar.d |= 262144;
        } catch (evtj e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleRestore");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "fillInSyncDetails", (char) 577, "ReverseTelephonySync.java")).q("Unable to get state from data store");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(final MessageCoreData messageCoreData, Uri uri, int i) {
        BiConsumer biConsumer;
        lt ltVar;
        for (final MessagePartCoreData messagePartCoreData : ((MessageData) messageCoreData).i) {
            ejyb.a(messageCoreData.C().equals(messagePartCoreData.B()));
            if (!messagePartCoreData.bm()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleRestore");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1091, "ReverseTelephonySync.java")).q("Part is not missing in telephony, ignoring");
            } else if (messagePartCoreData.aZ()) {
                HashMap map = new HashMap();
                try {
                    try {
                        ltVar = new lt();
                        String strR = messagePartCoreData.R();
                        if (strR != null) {
                            ltVar.h(strR.getBytes(StandardCharsets.US_ASCII));
                        }
                        String strU = messagePartCoreData.U();
                        if (strU != null) {
                            ltVar.k(strU.getBytes());
                        }
                    } catch (Throwable th) {
                        Map.EL.forEach(map, new BiConsumer() { // from class: cnnb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) throws IOException {
                                Uri uri2 = (Uri) obj;
                                InputStream inputStream = (InputStream) obj2;
                                ekrg ekrgVar = cnoc.a;
                                try {
                                    inputStream.close();
                                } catch (IOException e) {
                                    ekrw ekrwVarJ = cnoc.a.j();
                                    ekrwVarJ.X(eksq.a, "BugleRestore");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1190, "ReverseTelephonySync.java")).t("Error when closing file. URI: %s", uri2);
                                }
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer2) {
                                return BiConsumer$CC.$default$andThen(this, biConsumer2);
                            }
                        });
                        throw th;
                    }
                } catch (IOException | lj e) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleRestore");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1180, "ReverseTelephonySync.java")).D("Unable to open input stream. MessageId: %s, PartId: %s", messageCoreData.C(), messagePartCoreData.W());
                    biConsumer = new BiConsumer() { // from class: cnnb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) throws IOException {
                            Uri uri2 = (Uri) obj;
                            InputStream inputStream = (InputStream) obj2;
                            ekrg ekrgVar = cnoc.a;
                            try {
                                inputStream.close();
                            } catch (IOException e2) {
                                ekrw ekrwVarJ2 = cnoc.a.j();
                                ekrwVarJ2.X(eksq.a, "BugleRestore");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e2)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1190, "ReverseTelephonySync.java")).t("Error when closing file. URI: %s", uri2);
                            }
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer2) {
                            return BiConsumer$CC.$default$andThen(this, biConsumer2);
                        }
                    };
                }
                if (messagePartCoreData.t() == null) {
                    String strAb = messagePartCoreData.ab();
                    if (strAb == null) {
                        strAb = "";
                    }
                    ltVar.i(strAb.getBytes());
                    ltVar.d(106);
                    ltVar.k("text.txt".getBytes(StandardCharsets.US_ASCII));
                } else {
                    if (messagePartCoreData.V() != null) {
                        String strV = messagePartCoreData.V();
                        ejyb.e(strV);
                        File file = new File(strV);
                        Uri uri2 = Uri.parse("fake://uri/because/it/is/unused");
                        if (file.exists()) {
                            map.put(uri2, new FileInputStream(file));
                            ltVar.e = uri2;
                        } else {
                            biConsumer = new BiConsumer() { // from class: cnnb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.BiConsumer
                                public final void accept(Object obj, Object obj2) throws IOException {
                                    Uri uri22 = (Uri) obj;
                                    InputStream inputStream = (InputStream) obj2;
                                    ekrg ekrgVar = cnoc.a;
                                    try {
                                        inputStream.close();
                                    } catch (IOException e2) {
                                        ekrw ekrwVarJ2 = cnoc.a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleRestore");
                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e2)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1190, "ReverseTelephonySync.java")).t("Error when closing file. URI: %s", uri22);
                                    }
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer2) {
                                    return BiConsumer$CC.$default$andThen(this, biConsumer2);
                                }
                            };
                        }
                    } else {
                        ekrw ekrwVarH2 = a.h();
                        ekrwVarH2.X(eksq.a, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1145, "ReverseTelephonySync.java")).D("Local copy of part does not exist. MessageId: %s, PartId: %s", messageCoreData.C(), messagePartCoreData.W());
                        biConsumer = new BiConsumer() { // from class: cnnb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) throws IOException {
                                Uri uri22 = (Uri) obj;
                                InputStream inputStream = (InputStream) obj2;
                                ekrg ekrgVar = cnoc.a;
                                try {
                                    inputStream.close();
                                } catch (IOException e2) {
                                    ekrw ekrwVarJ2 = cnoc.a.j();
                                    ekrwVarJ2.X(eksq.a, "BugleRestore");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e2)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1190, "ReverseTelephonySync.java")).t("Error when closing file. URI: %s", uri22);
                                }
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer2) {
                                return BiConsumer$CC.$default$andThen(this, biConsumer2);
                            }
                        };
                    }
                    Map.EL.forEach(map, biConsumer);
                }
                Uri uriB = ((ceae) this.w.b()).b(ltVar, ContentUris.parseId(uri), map);
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleRestore");
                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1160, "ReverseTelephonySync.java")).I("New uri for part. PartId: %s, URI: %s, part.isText: %s", messagePartCoreData.W(), uriB, Boolean.valueOf(messagePartCoreData.bv()));
                String[] strArr = PartsTable.a;
                bsjh bsjhVar = new bsjh();
                bsjhVar.ap("insertPartIfNotAlreadyInserted");
                bsjhVar.t(false);
                bsjhVar.d(false);
                bsjhVar.D(new Function() { // from class: cnnc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsjl bsjlVar = (bsjl) obj;
                        ekrg ekrgVar = cnoc.a;
                        bsjlVar.j(messagePartCoreData.W());
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                if (messagePartCoreData.t() != null) {
                    bsjhVar.z(uriB);
                }
                bsjhVar.b().e();
                biConsumer = new BiConsumer() { // from class: cnnb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) throws IOException {
                        Uri uri22 = (Uri) obj;
                        InputStream inputStream = (InputStream) obj2;
                        ekrg ekrgVar = cnoc.a;
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            ekrw ekrwVarJ2 = cnoc.a.j();
                            ekrwVarJ2.X(eksq.a, "BugleRestore");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e2)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1190, "ReverseTelephonySync.java")).t("Error when closing file. URI: %s", uri22);
                        }
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer2) {
                        return BiConsumer$CC.$default$andThen(this, biConsumer2);
                    }
                };
                Map.EL.forEach(map, biConsumer);
            } else {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleRestore");
                ekrd ekrdVar2 = (ekrd) ekrwVarE2;
                ekrdVar2.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertPartIfNotAlreadyInserted", 1097, "ReverseTelephonySync.java")).D("Part was already synced, ignoring. Part Id: %s, MessageId: %s", messagePartCoreData.W(), messageCoreData.C());
            }
            if (i == 2 && messagePartCoreData.aX()) {
                ekrg ekrgVar = a;
                ekrw ekrwVarH3 = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH3.X(ekrzVar, "BugleRestore");
                ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                ekrdVar3.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "deleteCachedFile", 1197, "ReverseTelephonySync.java")).q("Removing local file copy");
                String strV2 = messagePartCoreData.V();
                if (strV2 == null || strV2.isEmpty()) {
                    ekrw ekrwVarH4 = ekrgVar.h();
                    ekrwVarH4.X(ekrzVar, "BugleRestore");
                    ((ekrd) ((ekrd) ekrwVarH4).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "deleteCachedFile", 1201, "ReverseTelephonySync.java")).D("Part does not have a local file copy. Skipping cache file deletion. PartId: %s, ContentType: %s", messagePartCoreData.W(), messagePartCoreData.R());
                } else {
                    if (strV2.length() == 0) {
                        ((ekrd) cnmb.a.j().h("com/google/android/apps/messaging/shared/telephony/ReverseSyncAttachmentsHandler", "removeLocalAttachment", 23, "ReverseSyncAttachmentsHandler.kt")).q("Provided uri is null or empty. Skipping deletion for Bugle attachment copy.");
                    } else {
                        File file2 = new File(strV2);
                        if (!file2.exists()) {
                            ((ekrd) cnmb.a.h().h("com/google/android/apps/messaging/shared/telephony/ReverseSyncAttachmentsHandler", "removeLocalAttachment", 31, "ReverseSyncAttachmentsHandler.kt")).t("File does not exist in directory. Skipping deletion for Bugle attachment copy. uri: %s", strV2);
                        } else if (file2.delete()) {
                            String[] strArr2 = PartsTable.a;
                            bsjh bsjhVar2 = new bsjh();
                            bsjhVar2.ap("updateLocalCachePathAfterLocalCopyDeletion");
                            bsjhVar2.s();
                            bsjhVar2.D(new Function() { // from class: cnnm
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    bsjl bsjlVar = (bsjl) obj;
                                    ekrg ekrgVar2 = cnoc.a;
                                    bsjlVar.j(messagePartCoreData.W());
                                    return bsjlVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bsjhVar2.b().e();
                        }
                    }
                    ekrw ekrwVarJ2 = ekrgVar.j();
                    ekrwVarJ2.X(ekrzVar, "BugleRestore");
                    ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "deleteCachedFile", 1220, "ReverseTelephonySync.java")).t("Failed to remove attachment copy. localCachePath: %s", strV2);
                }
            }
        }
        String[] strArr3 = PartsTable.a;
        bsjh bsjhVar3 = new bsjh();
        bsjhVar3.ap("insertRemainingParts");
        bsjhVar3.D(new Function() { // from class: cnnv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsjl bsjlVar = (bsjl) obj;
                ekrg ekrgVar2 = cnoc.a;
                bsjlVar.n(messageCoreData.C());
                return bsjlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsjhVar3.d(false);
        bsjhVar3.b().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(int i, int i2, Optional optional) {
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleRestore");
        int i3 = i - 1;
        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "logSyncFailed", 486, "ReverseTelephonySync.java")).r("Sync throttled or failed. Reason %d", i3);
        emgr emgrVar = (emgr) emgt.a.createBuilder();
        emgrVar.copyOnWrite();
        emgt emgtVar = (emgt) emgrVar.instance;
        emgtVar.c = i3;
        emgtVar.b |= 1;
        emgrVar.copyOnWrite();
        emgt emgtVar2 = (emgt) emgrVar.instance;
        emgtVar2.d = i2 - 1;
        emgtVar2.b |= 2;
        if (optional.isPresent()) {
            evqs evqsVarF = f((UUID) optional.get());
            emgrVar.copyOnWrite();
            emgt emgtVar3 = (emgt) emgrVar.instance;
            emgtVar3.b |= 4;
            emgtVar3.e = evqsVarF;
        }
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.TELEPHONY_REVERSE_SYNC_FAILED_EVENT;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        emgt emgtVar4 = (emgt) emgrVar.build();
        emgtVar4.getClass();
        ellhVar2.av = emgtVar4;
        ellhVar2.d |= 524288;
        ((aimb) this.s.b()).a().j(ellgVar, aioj.LOG_SPEC_REVERSE_TELEPHONY_SYNC_EVENTS);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r13v20, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean q(final brap brapVar, int i) {
        Cursor cursorQuery;
        long j;
        boolean z;
        String str;
        String str2;
        Uri uri;
        final brap brapVar2;
        Uri uriA;
        String strAd;
        ekgb ekgbVar;
        lg lgVar;
        ekrg ekrgVar = a;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "BugleRestore");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncSingleMessage", 882, "ReverseTelephonySync.java")).t("Syncing message. MessageId: %s", brapVar.q());
        final MessageCoreData messageCoreDataE = e(brapVar);
        Uri uriN = brapVar.n();
        if (uriN == null || (cursorQuery = this.h.getContentResolver().query(uriN, new String[]{"date"}, null, null, null)) == null) {
            z = false;
            j = 1000;
        } else {
            try {
                if (cursorQuery.moveToFirst()) {
                    ekrw ekrwVarH = ekrgVar.h();
                    ekrwVarH.X(ekrzVar, "BugleRestore");
                    j = 1000;
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "checkIfMessageStillExistsInTelephony", 1549, "ReverseTelephonySync.java")).I("Existing message found. messageCursor.getReceivedTimestamp(): %d, messageCursor.getReceivedTimestamp()/1000: %d, cursor.getLong: %d", Long.valueOf(brapVar.l()), Long.valueOf(brapVar.l() / 1000), Long.valueOf(cursorQuery.getLong(0)));
                } else {
                    j = 1000;
                }
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) != brapVar.l()) {
                        if (cursorQuery.getLong(0) == brapVar.l() / j) {
                        }
                        cursorQuery.close();
                    }
                    z = true;
                    cursorQuery.close();
                } else {
                    z = false;
                    cursorQuery.close();
                }
            } finally {
            }
        }
        Uri uriO = brapVar.o();
        Uri uriN2 = brapVar.n();
        boolean z2 = uriO != null && uriO.equals(brapVar.n());
        if (uriN2 != null && (z || z2)) {
            o(messageCoreDataE, uriN2, i);
            String[] strArr = MessagesTable.a;
            brdu brduVar = new brdu();
            brduVar.ap("markMessageAsAlreadySynced");
            brduVar.S(brapVar.n());
            brduVar.g(false);
            brduVar.w();
            brduVar.X(new Function() { // from class: cnmh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar = (brec) obj;
                    ekrg ekrgVar2 = cnoc.a;
                    brecVar.p(brapVar.q());
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brduVar.b().e();
            h(new Function() { // from class: cnmr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Integer.valueOf(((cnog) obj).f);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new BiFunction() { // from class: cnms
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    cnof cnofVar = (cnof) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    cnofVar.copyOnWrite();
                    cnog cnogVar = (cnog) cnofVar.instance;
                    cnog cnogVar2 = cnog.a;
                    cnogVar.f = iIntValue;
                    return cnofVar;
                }
            });
            return false;
        }
        ArrayList arrayList = ((MessageData) messageCoreDataE).i;
        if (!Collection.EL.stream(arrayList).allMatch(new Predicate() { // from class: cnnj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                MessagePartCoreData messagePartCoreData = (MessagePartCoreData) obj;
                ekrg ekrgVar2 = cnoc.a;
                String strV = messagePartCoreData.V();
                if (messagePartCoreData.bv()) {
                    return true;
                }
                return strV != null && new File(strV).exists();
            }
        })) {
            ekrw ekrwVarE2 = ekrgVar.e();
            ekrwVarE2.X(eksq.a, "BugleRestore");
            ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncSingleMessage", 905, "ReverseTelephonySync.java")).t("Ignoring message with attachment without a local copy. MessageId: %s", brapVar.q());
            j(brapVar);
            i();
            return false;
        }
        int iD = messageCoreDataE.d();
        if (iD != 0) {
            if (iD == 1 || iD == 3 || iD == 7) {
                ekrw ekrwVarE3 = ekrgVar.e();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarE3.X(ekrzVar2, "BugleRestore");
                ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertMmsNoParts", 1012, "ReverseTelephonySync.java")).t("Inserting mms to telephony. MessageId: %s", messageCoreDataE.C());
                final ParticipantsTable.BindData bindDataB = ((bbca) this.j.b()).b(messageCoreDataE.aB());
                ejyb.e(bindDataB);
                String[] strArr2 = PartsTable.a;
                bsjh bsjhVar = new bsjh();
                bsjhVar.ap("insertMmsNoParts");
                bsjhVar.D(new Function() { // from class: cnmu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsjl bsjlVar = (bsjl) obj;
                        ekrg ekrgVar2 = cnoc.a;
                        bsjlVar.n(messageCoreDataE.C());
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjhVar.d(true);
                bsjhVar.b().e();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MessagePartCoreData) it.next()).bH();
                }
                bojh bojhVarR = ((bakt) this.k.b()).r(messageCoreDataE.A());
                if (bojhVarR == null) {
                    ekrw ekrwVarJ = ekrgVar.j();
                    ekrwVarJ.X(ekrzVar2, "BugleRestore");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertMmsNoParts", 1037, "ReverseTelephonySync.java")).D("Unable to find conversation id for message. MessageId: %s, ConversationId: %s", messageCoreDataE.C(), messageCoreDataE.A());
                } else {
                    if (messageCoreDataE.cI()) {
                        try {
                            lx lxVar = new lx();
                            String strV = bindDataB.V();
                            if (strV == null) {
                                ekrw ekrwVarJ2 = a.j();
                                ekrwVarJ2.X(eksq.a, "BugleRestore");
                                ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "addReceivedMmsNoParts", 1355, "ReverseTelephonySync.java")).D("Message is sender's participant id phone number. MessageId: %s, ParticipantId: %s", messageCoreDataE.C(), bindDataB.R());
                                str = "syncSingleMessage";
                                str2 = "ReverseTelephonySync.java";
                            } else {
                                str = "syncSingleMessage";
                                lxVar.b(new lg(strV));
                                fcsu fcsuVar = this.k;
                                List listK = ((bakt) fcsuVar.b()).K(bojhVarR.C());
                                Optional optionalOfNullable = Optional.ofNullable(((bbca) this.j.b()).b(((SelfIdentityIdImpl) messageCoreDataE.v()).a));
                                if (optionalOfNullable.isEmpty() || ((ParticipantsTable.BindData) optionalOfNullable.get()).V() == null) {
                                    optionalOfNullable = Collection.EL.stream(listK).filter(new Predicate() { // from class: cnnp
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Predicate and(Predicate predicate) {
                                            return Predicate$CC.$default$and(this, predicate);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Predicate
                                        /* renamed from: negate */
                                        public final /* synthetic */ Predicate mo538negate() {
                                            return Predicate$CC.$default$negate(this);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Predicate or(Predicate predicate) {
                                            return Predicate$CC.$default$or(this, predicate);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Predicate
                                        public final boolean test(Object obj) {
                                            ekrg ekrgVar2 = cnoc.a;
                                            return ((ParticipantsTable.BindData) obj).r() != -2;
                                        }
                                    }).findFirst();
                                }
                                Optional optional = optionalOfNullable;
                                final String str3 = (String) optionalOfNullable.map(new Function() { // from class: cnnq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        ekrg ekrgVar2 = cnoc.a;
                                        return ((ParticipantsTable.BindData) obj).V();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse(null);
                                Stream streamFilter = Collection.EL.stream(listK).filter(new Predicate() { // from class: cnnr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    /* renamed from: negate */
                                    public final /* synthetic */ Predicate mo538negate() {
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                                        ekrg ekrgVar2 = cnoc.a;
                                        if (bindData.R().equals(str3)) {
                                            return false;
                                        }
                                        return !bindData.R().equals(bindDataB.R());
                                    }
                                });
                                int i2 = ekgb.d;
                                ekgb ekgbVar2 = (ekgb) streamFilter.collect(ekcv.a);
                                if (optional.isPresent() && ((ParticipantsTable.BindData) optional.get()).V() != null) {
                                    lxVar.a.f(new lg(((ParticipantsTable.BindData) optional.get()).V()), 151);
                                }
                                int i3 = 0;
                                for (int size = ekgbVar2.size(); i3 < size; size = size) {
                                    ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) ekgbVar2.get(i3);
                                    if (bindData.V() == null) {
                                        lgVar = new lg("ʼUNKNOWN_SENDER!ʼ");
                                        ekgbVar = ekgbVar2;
                                    } else {
                                        ekgbVar = ekgbVar2;
                                        lgVar = new lg(bindData.V());
                                    }
                                    lxVar.a.f(lgVar, 130);
                                    i3++;
                                    ekgbVar2 = ekgbVar;
                                }
                                if (!TextUtils.isEmpty(messageCoreDataE.av())) {
                                    lxVar.g(new lg(messageCoreDataE.av()));
                                }
                                str2 = "ReverseTelephonySync.java";
                                lxVar.f(messageCoreDataE.r() / j);
                                String strB = chxq.b(messageCoreDataE, bojhVarR);
                                if (strB != null) {
                                    lxVar.i(strB.getBytes(StandardCharsets.US_ASCII));
                                }
                                if (messageCoreDataE.cX()) {
                                    lxVar.e();
                                }
                                bojh bojhVarR2 = ((bakt) fcsuVar.b()).r(messageCoreDataE.A());
                                if (bojhVarR2 == null) {
                                    ekrw ekrwVarJ3 = a.j();
                                    ekrwVarJ3.X(eksq.a, "BugleRestore");
                                    ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "addReceivedMmsNoParts", 1431, "ReverseTelephonySync.java")).t("Missing conversation. ConversationId: %s", messageCoreDataE.A());
                                } else {
                                    final Uri uriK = this.n.k(this.h, lxVar, m(messageCoreDataE, i), null, cnqk.a(bojhVarR2.N()), messageCoreDataE.o() / j, null);
                                    if (uriK != null) {
                                        if (this.I.a()) {
                                            ((awlc) this.J.b()).d(new Consumer() { // from class: cnns
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj) {
                                                    ekrg ekrgVar2 = cnoc.a;
                                                    messageCoreDataE.aI();
                                                    ((cmvv) obj).d(uriK);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                        } else {
                                            this.A.ifPresent(new Consumer() { // from class: cnnt
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj) {
                                                    ekrg ekrgVar2 = cnoc.a;
                                                    cmvv cmvvVar = (cmvv) ((fcsu) obj).b();
                                                    messageCoreDataE.aI();
                                                    cmvvVar.d(uriK);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                        }
                                        uriA = ContentUris.withAppendedId(Telephony.Mms.CONTENT_URI, ContentUris.parseId(uriK));
                                        uri = null;
                                    }
                                }
                            }
                        } catch (li e) {
                            str = "syncSingleMessage";
                            str2 = "ReverseTelephonySync.java";
                            ekrw ekrwVarI = a.i();
                            ekrwVarI.X(eksq.a, "BugleRestore");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "addReceivedMmsNoParts", (char) 1348, "ReverseTelephonySync.java")).q("This should never happen");
                        }
                        uri = null;
                        uriA = null;
                    } else {
                        str = "syncSingleMessage";
                        str2 = "ReverseTelephonySync.java";
                        int iM = m(messageCoreDataE, i);
                        long jO = messageCoreDataE.o();
                        cnqj cnqjVarN = bojhVarR.N();
                        List listA = ((baqt) this.m.b()).a(messageCoreDataE.A(), true);
                        if (((Boolean) avos.b.e()).booleanValue()) {
                            strAd = chxq.b(messageCoreDataE, bojhVarR);
                        } else {
                            String strAw = messageCoreDataE.aw();
                            if (bojhVarR.k() != 2 || (strAd = bojhVarR.ad()) == null) {
                                strAd = strAw;
                            }
                        }
                        if (listA.isEmpty()) {
                            listA = ekgb.r("ʼUNKNOWN_SENDER!ʼ");
                        }
                        String[] strArr3 = (String[]) listA.toArray(new String[0]);
                        cmqj cmqjVar = this.n;
                        ceah ceahVar = new ceah();
                        long jL = messageCoreDataE.l();
                        int iB = messageCoreDataE.b();
                        int i4 = (iB < 128 || iB > 130) ? 129 : iB;
                        uri = null;
                        lz lzVarT = cmqjVar.T(strArr3, messageCoreDataE, ceahVar, jL, i4, jO, strAd == null ? null : strAd.getBytes(StandardCharsets.US_ASCII));
                        if (lzVarT == null) {
                            ekrw ekrwVarI2 = ekrgVar.i();
                            ekrwVarI2.X(ekrzVar2, "BugleRestore");
                            ekrd ekrdVar = (ekrd) ekrwVarI2;
                            ekrdVar.Z(eksk.MEDIUM);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "addSentMmsNoParts", 1270, str2)).q("Can not create SendReq");
                        } else {
                            Uri uriL = cmqjVar.l(this.h, lzVarT, iM, null, cnqk.a(cnqjVarN), null);
                            if (uriL != null) {
                                uriA = ContentUris.withAppendedId(Telephony.Mms.CONTENT_URI, ContentUris.parseId(uriL));
                            }
                        }
                        uriA = null;
                    }
                    if (uriA == null) {
                        ekrw ekrwVarJ4 = a.j();
                        ekrwVarJ4.X(eksq.a, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertMmsNoParts", 1052, str2)).t("Unable to store message in MMS. MessageId: %s", messageCoreDataE.C());
                        brapVar2 = brapVar;
                        uriA = uri;
                    } else {
                        brapVar2 = brapVar;
                    }
                }
            } else {
                ekrw ekrwVarJ5 = ekrgVar.j();
                ekrwVarJ5.X(eksq.a, "BugleRestore");
                ((ekrd) ((ekrd) ekrwVarJ5).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertMessageNoParts", 956, "ReverseTelephonySync.java")).B("Ignoring message with unknown type in reverse sync. MessageId: %s, Protocol: %s", messageCoreDataE.C(), messageCoreDataE.d());
            }
            brapVar2 = brapVar;
            str2 = "ReverseTelephonySync.java";
            str = "syncSingleMessage";
            uriA = null;
        } else {
            str = "syncSingleMessage";
            str2 = "ReverseTelephonySync.java";
            uri = null;
            bsje bsjeVarC = PartsTable.c();
            bsjeVarC.A("insertSms");
            brapVar2 = brapVar;
            bsjeVarC.h(new Function() { // from class: cnny
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bsjl bsjlVar = (bsjl) obj;
                    ekrg ekrgVar2 = cnoc.a;
                    bsjlVar.n(brapVar2.q());
                    return bsjlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarZ = bsjeVarC.b().z();
            if (ekgbVarZ.isEmpty()) {
                ekrw ekrwVarJ6 = ekrgVar.j();
                ekrwVarJ6.X(eksq.a, "BugleRestore");
                ((ekrd) ((ekrd) ekrwVarJ6).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertSms", 974, str2)).t("SMS Message without any parts. MessageId: %s", brapVar2.q());
                ((aill) this.t.b()).e("Bugle.Telephony.ReverseSync.WeirdSmsReason", 1);
                uriA = uri;
            } else {
                if (ekgbVarZ.size() > 1) {
                    ekrw ekrwVarJ7 = ekrgVar.j();
                    ekrwVarJ7.X(eksq.a, "BugleRestore");
                    ((ekrd) ((ekrd) ekrwVarJ7).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "insertSms", 982, str2)).B("SMS Message with multiple parts. MessageId: %s, parts.size(): %d", brapVar2.q(), ekgbVarZ.size());
                    ((aill) this.t.b()).e("Bugle.Telephony.ReverseSync.WeirdSmsReason", 2);
                    ekgbVarZ = ekgb.r((PartsTable.BindData) ekgbVarZ.get(0));
                }
                uriA = this.q.a((MessagesTable.BindData) brapVar2.cQ(), ekgbVarZ);
            }
        }
        if (uriA == null) {
            i();
            return false;
        }
        ekrw ekrwVarE4 = a.e();
        ekrwVarE4.X(eksq.a, "BugleRestore");
        String str4 = str;
        ((ekrd) ((ekrd) ekrwVarE4).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", str4, 915, str2)).t("Restored message. newMessageUri: %s", uriA);
        String[] strArr4 = MessagesTable.a;
        brdu brduVar2 = new brdu();
        brduVar2.ap(str4);
        brduVar2.S(uriA);
        int iIntValue = MessagesTable.g().intValue();
        int iIntValue2 = MessagesTable.g().intValue();
        if (iIntValue2 < 49060) {
            dqru.x("old_sms_message_uri", iIntValue2);
        }
        if (iIntValue >= 49060) {
            brduVar2.a.put("old_sms_message_uri", uriA.toString());
        }
        brduVar2.X(new Function() { // from class: cnno
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                ekrg ekrgVar2 = cnoc.a;
                brecVar.p(brapVar2.q());
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brduVar2.b().e();
        o(messageCoreDataE, uriA, i);
        j(brapVar2);
        h(new Function() { // from class: cnmf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((cnog) obj).h);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new BiFunction() { // from class: cnmg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ BiFunction andThen(Function function) {
                return BiFunction$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                cnof cnofVar = (cnof) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                cnofVar.copyOnWrite();
                cnog cnogVar = (cnog) cnofVar.instance;
                cnog cnogVar2 = cnog.a;
                cnogVar.h = iIntValue3;
                return cnofVar;
            }
        });
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnlo
    public final cnqj a(final ConversationIdType conversationIdType) {
        return (cnqj) this.i.c("fixThread", new ejxr() { // from class: cnmz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                cnqj cnqjVarB;
                botb botbVarE = botm.e();
                botbVarE.A("fixThread");
                final ConversationIdType conversationIdType2 = conversationIdType;
                botbVarE.i(new Function() { // from class: cnme
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        botl botlVar = (botl) obj;
                        ekrg ekrgVar = cnoc.a;
                        botlVar.r(conversationIdType2);
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bopr boprVar = (bopr) botbVarE.b().p();
                cnoc cnocVar = this.a;
                try {
                    if (!boprVar.moveToFirst()) {
                        ekrw ekrwVarJ = cnoc.a.j();
                        ekrwVarJ.X(eksq.a, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "fixThreadIdInTransaction", 1617, "ReverseTelephonySync.java")).t("Conversation was removed before it was fixed. ConversationId: %s", conversationIdType2);
                        cnqjVarB = new cnqj();
                    } else if (!((cnmc) cnocVar.e.b()).a()) {
                        ekrw ekrwVarJ2 = cnoc.a.j();
                        ekrwVarJ2.X(eksq.a, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "fixThreadIdInTransaction", 1623, "ReverseTelephonySync.java")).t("No sync permissions to fix conversation. ConversationId: %s", conversationIdType2);
                        cnqjVarB = boprVar.k();
                    } else if (boprVar.v()) {
                        Optional optionalC = cnocVar.c(boprVar, 1);
                        if (optionalC.isEmpty()) {
                            ekrw ekrwVarJ3 = cnoc.a.j();
                            ekrwVarJ3.X(eksq.a, "BugleRestore");
                            ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "fixThreadIdInTransaction", 1637, "ReverseTelephonySync.java")).t("Unable to create thread id for conversation. ConversationId: %s", conversationIdType2);
                            cnqjVarB = boprVar.k();
                        } else {
                            cnqjVarB = cnqj.b(((Long) optionalC.get()).longValue());
                        }
                    } else {
                        ekrw ekrwVarJ4 = cnoc.a.j();
                        ekrwVarJ4.X(eksq.a, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "fixThreadIdInTransaction", 1629, "ReverseTelephonySync.java")).t("Conversation is not awaiting reverse sync. ConversationId: %s", conversationIdType2);
                        cnqjVarB = boprVar.k();
                    }
                    boprVar.close();
                    return cnqjVarB;
                } catch (Throwable th) {
                    try {
                        boprVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.r.m(new ejvr() { // from class: cnmq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cnoh cnohVar = (cnoh) obj;
                cnoe cnoeVar = (cnoe) cnohVar.toBuilder();
                if (cnohVar.d.size() >= Math.max(((Integer) cnoc.b.e()).intValue(), ((Integer) cnoj.a.e()).intValue())) {
                    cnoeVar.copyOnWrite();
                    cnoh cnohVar2 = (cnoh) cnoeVar.instance;
                    cnohVar2.a();
                    cnohVar2.d.remove(0);
                }
                evvp evvpVarC = evxc.c(this.a.c.f().toEpochMilli());
                cnoeVar.copyOnWrite();
                cnoh cnohVar3 = (cnoh) cnoeVar.instance;
                evvpVarC.getClass();
                cnohVar3.a();
                cnohVar3.d.add(evvpVarC);
                cnof cnofVar = (cnof) cnog.a.createBuilder();
                cnofVar.copyOnWrite();
                ((cnog) cnofVar.instance).b = true;
                cnofVar.copyOnWrite();
                ((cnog) cnofVar.instance).c = 0;
                cnog cnogVar = (cnog) cnofVar.build();
                cnoeVar.copyOnWrite();
                cnoh cnohVar4 = (cnoh) cnoeVar.instance;
                cnogVar.getClass();
                cnohVar4.c = cnogVar;
                cnohVar4.b |= 1;
                return (cnoh) cnoeVar.build();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional c(final bopr boprVar, int i) {
        cnqj cnqjVarB = ((avmr) this.E.b()).b((bojh) boprVar.cQ());
        Optional optionalEmpty = cnqjVarB.d() ? Optional.empty() : Optional.of(Long.valueOf(cnqjVarB.a()));
        if (optionalEmpty.isEmpty()) {
            return optionalEmpty;
        }
        Long l = (Long) optionalEmpty.get();
        long jLongValue = l.longValue();
        ejyb.a(jLongValue != -1);
        String[] strArr = botm.a;
        bote boteVar = new bote();
        boteVar.ap("createThreadForConversationAndSyncOneMessage-conversations");
        boteVar.X(new cnqj(jLongValue));
        boteVar.i(false);
        boteVar.f(boprVar.h());
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("createThreadForConversationAndSyncOneMessage");
        brdrVarD.h(new Function() { // from class: cnml
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                ekrg ekrgVar = cnoc.a;
                brecVar.c();
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdrVarD.h(new Function() { // from class: cnmm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                ekrg ekrgVar = cnoc.a;
                brecVar.m(boprVar.h());
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brap brapVar = (brap) brdrVarD.b().p();
        while (brapVar.moveToNext()) {
            try {
                final MessageCoreData messageCoreDataE = e(brapVar);
                if (!messageCoreDataE.cY()) {
                    Iterator it = ((MessageData) messageCoreDataE).i.iterator();
                    boolean zBv = true;
                    while (it.hasNext()) {
                        zBv &= ((MessagePartCoreData) it.next()).bv();
                    }
                    if (zBv) {
                        if (q(brapVar, i)) {
                            break;
                        }
                    }
                }
                String[] strArr2 = PartsTable.a;
                bsjh bsjhVar = new bsjh();
                bsjhVar.ap("markAllPartsAsMissing");
                bsjhVar.t(true);
                bsjhVar.D(new Function() { // from class: cnmo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsjl bsjlVar = (bsjl) obj;
                        ekrg ekrgVar = cnoc.a;
                        bsjlVar.n(messageCoreDataE.C());
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjhVar.b().e();
            } catch (Throwable th) {
                try {
                    brapVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        brapVar.close();
        return Optional.of(l);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r30v0, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r30v2, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01df A[Catch: all -> 0x050e, TryCatch #7 {all -> 0x050e, blocks: (B:3:0x0016, B:5:0x0043, B:8:0x0066, B:10:0x0072, B:11:0x0074, B:13:0x0078, B:30:0x01a2, B:32:0x01df, B:33:0x01e1, B:35:0x01e9, B:42:0x0210, B:44:0x0260, B:45:0x0279, B:48:0x02cb, B:49:0x02d0, B:39:0x01fa, B:51:0x02d4, B:104:0x050d, B:103:0x050a, B:82:0x043e, B:87:0x0498, B:96:0x0500, B:95:0x04fd, B:17:0x00b8, B:19:0x00c7, B:21:0x00ce, B:23:0x00dc, B:25:0x00f4, B:27:0x0186, B:29:0x0191, B:28:0x018c, B:24:0x00f1, B:16:0x009c, B:83:0x048e, B:85:0x0494, B:100:0x0505, B:92:0x04f8), top: B:122:0x0016, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01fa A[Catch: all -> 0x050e, TryCatch #7 {all -> 0x050e, blocks: (B:3:0x0016, B:5:0x0043, B:8:0x0066, B:10:0x0072, B:11:0x0074, B:13:0x0078, B:30:0x01a2, B:32:0x01df, B:33:0x01e1, B:35:0x01e9, B:42:0x0210, B:44:0x0260, B:45:0x0279, B:48:0x02cb, B:49:0x02d0, B:39:0x01fa, B:51:0x02d4, B:104:0x050d, B:103:0x050a, B:82:0x043e, B:87:0x0498, B:96:0x0500, B:95:0x04fd, B:17:0x00b8, B:19:0x00c7, B:21:0x00ce, B:23:0x00dc, B:25:0x00f4, B:27:0x0186, B:29:0x0191, B:28:0x018c, B:24:0x00f1, B:16:0x009c, B:83:0x048e, B:85:0x0494, B:100:0x0505, B:92:0x04f8), top: B:122:0x0016, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0260 A[Catch: all -> 0x050e, TryCatch #7 {all -> 0x050e, blocks: (B:3:0x0016, B:5:0x0043, B:8:0x0066, B:10:0x0072, B:11:0x0074, B:13:0x0078, B:30:0x01a2, B:32:0x01df, B:33:0x01e1, B:35:0x01e9, B:42:0x0210, B:44:0x0260, B:45:0x0279, B:48:0x02cb, B:49:0x02d0, B:39:0x01fa, B:51:0x02d4, B:104:0x050d, B:103:0x050a, B:82:0x043e, B:87:0x0498, B:96:0x0500, B:95:0x04fd, B:17:0x00b8, B:19:0x00c7, B:21:0x00ce, B:23:0x00dc, B:25:0x00f4, B:27:0x0186, B:29:0x0191, B:28:0x018c, B:24:0x00f1, B:16:0x009c, B:83:0x048e, B:85:0x0494, B:100:0x0505, B:92:0x04f8), top: B:122:0x0016, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02cb A[Catch: all -> 0x050e, TryCatch #7 {all -> 0x050e, blocks: (B:3:0x0016, B:5:0x0043, B:8:0x0066, B:10:0x0072, B:11:0x0074, B:13:0x0078, B:30:0x01a2, B:32:0x01df, B:33:0x01e1, B:35:0x01e9, B:42:0x0210, B:44:0x0260, B:45:0x0279, B:48:0x02cb, B:49:0x02d0, B:39:0x01fa, B:51:0x02d4, B:104:0x050d, B:103:0x050a, B:82:0x043e, B:87:0x0498, B:96:0x0500, B:95:0x04fd, B:17:0x00b8, B:19:0x00c7, B:21:0x00ce, B:23:0x00dc, B:25:0x00f4, B:27:0x0186, B:29:0x0191, B:28:0x018c, B:24:0x00f1, B:16:0x009c, B:83:0x048e, B:85:0x0494, B:100:0x0505, B:92:0x04f8), top: B:122:0x0016, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0335 A[Catch: all -> 0x0501, TRY_LEAVE, TryCatch #1 {all -> 0x0501, blocks: (B:53:0x032f, B:55:0x0335, B:61:0x036d, B:62:0x039f, B:64:0x03a5), top: B:110:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0494 A[Catch: all -> 0x04f6, LOOP:2: B:112:0x048e->B:85:0x0494, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x04f6, blocks: (B:83:0x048e, B:85:0x0494), top: B:112:0x048e, outer: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, Optional optional) {
        int i2;
        boolean z;
        int i3;
        aioj aiojVar;
        cnog cnogVar;
        fcsu fcsuVar;
        ellh ellhVar;
        bopr boprVar;
        bopr boprVar2;
        Throwable th;
        brap brapVar;
        cnog cnogVar2;
        String str = "mergeThreadsIfMoreThanOne";
        try {
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrwVarH.X(eksq.a, "BugleRestore");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "reverseSyncInternal", 328, "ReverseTelephonySync.java")).t("Starting reverse sync. Sync mode: %s", emgv.a(i));
            if (((cnmc) this.e.b()).a()) {
                try {
                    cnogVar2 = ((cnoh) this.r.l()).c;
                    if (cnogVar2 == null) {
                        cnogVar2 = cnog.a;
                    }
                } catch (evtj e) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleRestore");
                    i2 = 1;
                    z = false;
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncInProgress", (char) 598, "ReverseTelephonySync.java")).q("Incorrect protobuf in settings store");
                }
                if (cnogVar2.b) {
                    ekrw ekrwVarJ2 = ekrgVar.j();
                    ekrwVarJ2.X(eksq.a, "BugleRestore");
                    ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "reverseSyncInternal", 336, "ReverseTelephonySync.java")).t("Sync is in progress, not initializing - resuming instead. Sync mode: %s", emgv.a(i));
                    i3 = 1;
                    fcsu fcsuVar2 = this.s;
                    ailn ailnVarA = ((aimb) fcsuVar2.b()).a();
                    ellh ellhVar2 = ellh.a;
                    ellg ellgVar = (ellg) ellhVar2.createBuilder();
                    ellf ellfVar = ellf.TELEPHONY_REVERSE_SYNC_RESUMED_EVENT;
                    ellgVar.copyOnWrite();
                    ellh ellhVar3 = (ellh) ellgVar.instance;
                    ellhVar3.j = ellfVar.f11do;
                    ellhVar3.b |= 1;
                    aiojVar = aioj.LOG_SPEC_REVERSE_TELEPHONY_SYNC_EVENTS;
                    ailnVarA.j(ellgVar, aiojVar);
                    cnogVar = ((cnoh) this.r.m(new ejvr() { // from class: cnna
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            cnoh cnohVar = (cnoh) obj;
                            ekrg ekrgVar2 = cnoc.a;
                            cnoe cnoeVar = (cnoe) cnohVar.toBuilder();
                            cnog cnogVar3 = cnog.a;
                            cnof cnofVar = (cnof) cnogVar3.createBuilder();
                            cnog cnogVar4 = cnohVar.c;
                            if (cnogVar4 != null) {
                                cnogVar3 = cnogVar4;
                            }
                            int i4 = cnogVar3.c + 1;
                            cnofVar.copyOnWrite();
                            ((cnog) cnofVar.instance).c = i4;
                            cnoeVar.a((cnog) cnofVar.build());
                            return (cnoh) cnoeVar.build();
                        }
                    })).c;
                    if (cnogVar == null) {
                        cnogVar = cnog.a;
                    }
                    int i4 = cnogVar.c - 1;
                    if (i == i3 || i4 < ((Integer) g.e()).intValue()) {
                        if (i != 2) {
                            ellhVar = ellhVar2;
                            fcsuVar = fcsuVar2;
                            if (i4 < ((Long) this.H.b()).longValue()) {
                            }
                            ekrw ekrwVarJ3 = a.j();
                            ekrwVarJ3.X(eksq.a, "BugleRestore");
                            ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "logRetryFailure", 425, "ReverseTelephonySync.java")).B("Unable to complete reverse sync. Sync mode: %s, retries: %s", emgv.a(i), i4);
                            emgr emgrVar = (emgr) emgt.a.createBuilder();
                            emgrVar.copyOnWrite();
                            emgt emgtVar = (emgt) emgrVar.instance;
                            emgtVar.c = 1;
                            emgtVar.b |= 1;
                            emgrVar.copyOnWrite();
                            emgt emgtVar2 = (emgt) emgrVar.instance;
                            emgtVar2.d = i - 1;
                            emgtVar2.b |= 2;
                            if (optional.isPresent()) {
                                evqs evqsVarF = f((UUID) optional.get());
                                emgrVar.copyOnWrite();
                                emgt emgtVar3 = (emgt) emgrVar.instance;
                                emgtVar3.b |= 4;
                                emgtVar3.e = evqsVarF;
                            }
                            ellg ellgVar2 = (ellg) ellh.a.createBuilder();
                            ellf ellfVar2 = ellf.TELEPHONY_REVERSE_SYNC_FAILED_EVENT;
                            ellgVar2.copyOnWrite();
                            ellh ellhVar4 = (ellh) ellgVar2.instance;
                            ellhVar4.j = ellfVar2.f11do;
                            ellhVar4.b |= 1;
                            ellgVar2.copyOnWrite();
                            ellh ellhVar5 = (ellh) ellgVar2.instance;
                            emgt emgtVar4 = (emgt) emgrVar.build();
                            emgtVar4.getClass();
                            ellhVar5.av = emgtVar4;
                            ellhVar5.d |= 524288;
                            n(ellgVar2, i, optional);
                            ((aimb) this.s.b()).a().j(ellgVar2, aioj.LOG_SPEC_REVERSE_TELEPHONY_SYNC_EVENTS);
                            k();
                            if (i != 2) {
                                throw new cnmd();
                            }
                        } else {
                            fcsuVar = fcsuVar2;
                            ellhVar = ellhVar2;
                        }
                        ekrg ekrgVar2 = a;
                        ekrw ekrwVarH2 = ekrgVar2.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH2.X(ekrzVar, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncConversations", 718, "ReverseTelephonySync.java")).q("Syncing conversations");
                        botb botbVarE = botm.e();
                        botbVarE.A("syncConversations");
                        botbVarE.i(new Function() { // from class: cnmt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                botl botlVar = (botl) obj;
                                ekrg ekrgVar3 = cnoc.a;
                                int iIntValue = botm.g().intValue();
                                if (iIntValue < 49060) {
                                    dqru.x("awaiting_reverse_sync", iIntValue);
                                }
                                botlVar.ap(new dqty("conversations.awaiting_reverse_sync", 1, 1));
                                return botlVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bopp boppVar = botm.c;
                        ellh ellhVar6 = ellhVar;
                        botbVarE.e(new bosy(boppVar.r, false), new bosy(boppVar.a, false));
                        boprVar = (bopr) botbVarE.b().p();
                        long j = 0;
                        while (boprVar.moveToNext()) {
                            try {
                                ekrw ekrwVarE = ekrgVar2.e();
                                ekrwVarE.X(ekrzVar, "BugleRestore");
                                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncConversations", 733, "ReverseTelephonySync.java")).t("Syncing conversation: %s", boprVar.h());
                                Optional optionalC = c(boprVar, i);
                                if (optionalC.isEmpty()) {
                                    try {
                                        h(new Function() { // from class: cnmi
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                return Integer.valueOf(((cnog) obj).d);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }, new BiFunction() { // from class: cnmj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ BiFunction andThen(Function function) {
                                                return BiFunction$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.BiFunction
                                            public final Object apply(Object obj, Object obj2) {
                                                cnof cnofVar = (cnof) obj;
                                                int iIntValue = ((Integer) obj2).intValue();
                                                cnofVar.copyOnWrite();
                                                cnog cnogVar3 = (cnog) cnofVar.instance;
                                                cnog cnogVar4 = cnog.a;
                                                cnogVar3.d = iIntValue;
                                                return cnofVar;
                                            }
                                        });
                                    } catch (Throwable th2) {
                                        th = th2;
                                        boprVar2 = boprVar;
                                        try {
                                            boprVar2.close();
                                            throw th;
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                            throw th;
                                        }
                                    }
                                } else {
                                    final long jLongValue = ((Long) optionalC.get()).longValue();
                                    h(new Function() { // from class: cnni
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            return Integer.valueOf(((cnog) obj).g);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }, new BiFunction() { // from class: cnnk
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ BiFunction andThen(Function function) {
                                            return BiFunction$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.BiFunction
                                        public final Object apply(Object obj, Object obj2) {
                                            cnof cnofVar = (cnof) obj;
                                            int iIntValue = ((Integer) obj2).intValue();
                                            cnofVar.copyOnWrite();
                                            cnog cnogVar3 = (cnog) cnofVar.instance;
                                            cnog cnogVar4 = cnog.a;
                                            cnogVar3.g = iIntValue;
                                            return cnofVar;
                                        }
                                    });
                                    botb botbVarE2 = botm.e();
                                    botbVarE2.A(str);
                                    botbVarE2.i(new Function() { // from class: cnnx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            botl botlVar = (botl) obj;
                                            ekrg ekrgVar3 = cnoc.a;
                                            botlVar.L(cnqj.b(jLongValue));
                                            return botlVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    ekgb ekgbVarZ = botbVarE2.b().z();
                                    int i5 = 0;
                                    int i6 = 1;
                                    while (i6 < ekgbVarZ.size()) {
                                        ConversationIdType conversationIdTypeC = ((bojh) ekgbVarZ.get(i6)).C();
                                        ekrw ekrwVarH3 = ekrgVar2.h();
                                        ekrwVarH3.X(ekrzVar, "BugleRestore");
                                        boprVar2 = boprVar;
                                        try {
                                            String str2 = str;
                                            ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", str, 464, "ReverseTelephonySync.java")).D("Merging two conversations. oldConversationId: %s, newConversationId: %s", conversationIdTypeC, ((bojh) ekgbVarZ.get(0)).C());
                                            bvdk bvdkVarS = ((bakt) this.k.b()).s(conversationIdTypeC);
                                            if (bvdkVarS == null) {
                                                bvdkVarS = bvdk.UNARCHIVED;
                                            }
                                            ((bapp) this.l.b()).a(conversationIdTypeC, ((bojh) ekgbVarZ.get(0)).C(), bvdkVarS);
                                            i5++;
                                            i6++;
                                            boprVar = boprVar2;
                                            str = str2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            boprVar2.close();
                                            throw th;
                                        }
                                    }
                                    String str3 = str;
                                    bopr boprVar3 = boprVar;
                                    if (i5 > 0) {
                                        h(new Function() { // from class: cnnd
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                return Integer.valueOf(((cnog) obj).i);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }, new BiFunction() { // from class: cnne
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ BiFunction andThen(Function function) {
                                                return BiFunction$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.BiFunction
                                            public final Object apply(Object obj, Object obj2) {
                                                cnof cnofVar = (cnof) obj;
                                                int iIntValue = ((Integer) obj2).intValue();
                                                cnofVar.copyOnWrite();
                                                cnog cnogVar3 = (cnog) cnofVar.instance;
                                                cnog cnogVar4 = cnog.a;
                                                cnogVar3.i = iIntValue;
                                                return cnofVar;
                                            }
                                        });
                                    }
                                    j++;
                                    if (i == 2 && j % ((Long) this.G.b()).longValue() == 0) {
                                        g();
                                    }
                                    boprVar = boprVar3;
                                    str = str3;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                boprVar2 = boprVar;
                            }
                        }
                        boprVar.close();
                        ekrw ekrwVarH4 = ekrgVar2.h();
                        ekrwVarH4.X(ekrzVar, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarH4).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncMessages", 829, "ReverseTelephonySync.java")).q("Syncing messages");
                        brdr brdrVarD = MessagesTable.d();
                        brdrVarD.A("syncMessages");
                        brdrVarD.h(new Function() { // from class: cnnl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                brec brecVar = (brec) obj;
                                ekrg ekrgVar3 = cnoc.a;
                                brecVar.c();
                                return brecVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bran branVar = MessagesTable.c;
                        brdrVarD.d(new brdo(branVar.i, false), new brdo(branVar.a, false));
                        brapVar = (brap) brdrVarD.b().p();
                        while (brapVar.moveToNext()) {
                            try {
                                q(brapVar, i);
                            } finally {
                            }
                        }
                        brapVar.close();
                        ellg ellgVar3 = (ellg) ellhVar6.createBuilder();
                        ellf ellfVar3 = ellf.TELEPHONY_REVERSE_SYNC_COMPLETED_EVENT;
                        ellgVar3.copyOnWrite();
                        ellh ellhVar7 = (ellh) ellgVar3.instance;
                        ellhVar7.j = ellfVar3.f11do;
                        ellhVar7.b |= 1;
                        n(ellgVar3, i, optional);
                        ((aimb) fcsuVar.b()).a().j(ellgVar3, aiojVar);
                        k();
                        ((cldx) this.y.b()).b();
                        ekrw ekrwVarH5 = ekrgVar2.h();
                        ekrwVarH5.X(ekrzVar, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarH5).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "reverseSyncInternal", 401, "ReverseTelephonySync.java")).t("Reverse sync completed. Sync Mode: %s", emgv.a(i));
                    } else {
                        ekrw ekrwVarJ32 = a.j();
                        ekrwVarJ32.X(eksq.a, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarJ32).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "logRetryFailure", 425, "ReverseTelephonySync.java")).B("Unable to complete reverse sync. Sync mode: %s, retries: %s", emgv.a(i), i4);
                        emgr emgrVar2 = (emgr) emgt.a.createBuilder();
                        emgrVar2.copyOnWrite();
                        emgt emgtVar5 = (emgt) emgrVar2.instance;
                        emgtVar5.c = 1;
                        emgtVar5.b |= 1;
                        emgrVar2.copyOnWrite();
                        emgt emgtVar22 = (emgt) emgrVar2.instance;
                        emgtVar22.d = i - 1;
                        emgtVar22.b |= 2;
                        if (optional.isPresent()) {
                        }
                        ellg ellgVar22 = (ellg) ellh.a.createBuilder();
                        ellf ellfVar22 = ellf.TELEPHONY_REVERSE_SYNC_FAILED_EVENT;
                        ellgVar22.copyOnWrite();
                        ellh ellhVar42 = (ellh) ellgVar22.instance;
                        ellhVar42.j = ellfVar22.f11do;
                        ellhVar42.b |= 1;
                        ellgVar22.copyOnWrite();
                        ellh ellhVar52 = (ellh) ellgVar22.instance;
                        emgt emgtVar42 = (emgt) emgrVar2.build();
                        emgtVar42.getClass();
                        ellhVar52.av = emgtVar42;
                        ellhVar52.d |= 524288;
                        n(ellgVar22, i, optional);
                        ((aimb) this.s.b()).a().j(ellgVar22, aioj.LOG_SPEC_REVERSE_TELEPHONY_SYNC_EVENTS);
                        k();
                        if (i != 2) {
                        }
                    }
                } else {
                    z = false;
                    i2 = 1;
                    if (((cnoj) this.z.b()).a()) {
                        p(3, i, optional);
                    } else {
                        if (i != i2) {
                            g();
                        } else if (((cmrp) this.C.b()).am() != 0) {
                            p(5, i2, optional);
                            ((ayjj) this.D.b()).a(z).j();
                        }
                        ekrg ekrgVar3 = a;
                        ekrw ekrwVarH6 = ekrgVar3.h();
                        ekrz ekrzVar2 = eksq.a;
                        ekrwVarH6.X(ekrzVar2, "BugleRestore");
                        i3 = i2;
                        ((ekrd) ((ekrd) ekrwVarH6).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "pauseForwardSync", 416, "ReverseTelephonySync.java")).q("Starting Reverse Telephony Sync. Pausing forward sync.");
                        eijx.h(new eooy() { // from class: cnnu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooy
                            public final ListenableFuture a() {
                                cobl coblVar = (cobl) this.a.f.b();
                                return auvw.a(ejaa.a(coblVar.e, coblVar.f, new cobf(coblVar, null)));
                            }
                        }, this.d).k(auvh.b(), eoqg.a);
                        ekrw ekrwVarH7 = ekrgVar3.h();
                        ekrwVarH7.X(ekrzVar2, "BugleRestore");
                        ((ekrd) ((ekrd) ekrwVarH7).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "initializeReverseSync", 604, "ReverseTelephonySync.java")).t("Initializing reverse sync. Sync mode: %s", emgv.a(i));
                        ailn ailnVarA2 = ((aimb) this.s.b()).a();
                        ellg ellgVar4 = (ellg) ellh.a.createBuilder();
                        ellf ellfVar4 = ellf.TELEPHONY_REVERSE_SYNC_STARTED_EVENT;
                        ellgVar4.copyOnWrite();
                        ellh ellhVar8 = (ellh) ellgVar4.instance;
                        ellhVar8.j = ellfVar4.f11do;
                        ellhVar8.b |= 1;
                        ailnVarA2.j(ellgVar4, aioj.LOG_SPEC_REVERSE_TELEPHONY_SYNC_EVENTS);
                        ((cnpw) this.B.b()).f(evwz.b(this.c.f()));
                        this.i.d("initializeReverseSync", i == 2 ? new Runnable() { // from class: cnmw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                String[] strArr = botm.a;
                                bote boteVar = new bote();
                                boteVar.ap("initializeIncrementalReverseSyncInTransaction-conversations");
                                boteVar.ak();
                                boteVar.i(true);
                                boteVar.ad(new Function() { // from class: cnmn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        botl botlVar = (botl) obj;
                                        ekrg ekrgVar4 = cnoc.a;
                                        botlVar.L(new cnqj());
                                        return botlVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                boteVar.b().e();
                                String[] strArr2 = MessagesTable.a;
                                brdu brduVar = new brdu();
                                brduVar.ap("initializeIncrementalReverseSyncInTransaction-messages");
                                brduVar.g(true);
                                brduVar.w();
                                brduVar.X(new Function() { // from class: cnmy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        brec brecVar = (brec) obj;
                                        ekrg ekrgVar4 = cnoc.a;
                                        brecVar.ad();
                                        return brecVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                brduVar.b().e();
                                this.a.b();
                            }
                        } : new Runnable() { // from class: cnmx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                String[] strArr = botm.a;
                                bote boteVar = new bote();
                                boteVar.ap("initializeReverseSyncInTransaction-conversations");
                                boteVar.ak();
                                boteVar.i(true);
                                boteVar.X(new cnqj());
                                boteVar.ad(new Function() { // from class: cnnf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        botl botlVar = (botl) obj;
                                        ekrg ekrgVar4 = cnoc.a;
                                        botlVar.ap(new dqpj("conversations.sms_thread_id", 2, Long.valueOf(cnqk.a(new cnqj()))));
                                        return botlVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                boteVar.b().e();
                                String[] strArr2 = MessagesTable.a;
                                brdu brduVar = new brdu();
                                brduVar.ap("initializeReverseSyncInTransaction-messages");
                                brduVar.g(true);
                                brduVar.T();
                                brduVar.ag("old_sms_message_uri", new dqxl("sms_message_uri", new Object[0]));
                                brduVar.X(new Function() { // from class: cnng
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        brec brecVar = (brec) obj;
                                        ekrg ekrgVar4 = cnoc.a;
                                        brecVar.ac();
                                        return brecVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                brduVar.b().e();
                                String[] strArr3 = PartsTable.a;
                                bsjh bsjhVar = new bsjh();
                                bsjhVar.ap("initializeReverseSyncInTransaction-parts");
                                bsjhVar.t(true);
                                bsjhVar.D(new Function() { // from class: cnnh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        bsjl bsjlVar = (bsjl) obj;
                                        ekrg ekrgVar4 = cnoc.a;
                                        int iIntValue = PartsTable.e().intValue();
                                        if (iIntValue < 52030) {
                                            dqru.x("missing_entry_in_telephony", iIntValue);
                                        }
                                        bsjlVar.ap(new dqty("parts.missing_entry_in_telephony", 1, 0));
                                        return bsjlVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                bsjhVar.ak();
                                bsjhVar.b().e();
                                this.a.b();
                            }
                        });
                        ((cpeo) this.u.b()).a(10, 3);
                        fcsu fcsuVar22 = this.s;
                        ailn ailnVarA3 = ((aimb) fcsuVar22.b()).a();
                        ellh ellhVar22 = ellh.a;
                        ellg ellgVar5 = (ellg) ellhVar22.createBuilder();
                        ellf ellfVar5 = ellf.TELEPHONY_REVERSE_SYNC_RESUMED_EVENT;
                        ellgVar5.copyOnWrite();
                        ellh ellhVar32 = (ellh) ellgVar5.instance;
                        ellhVar32.j = ellfVar5.f11do;
                        ellhVar32.b |= 1;
                        aiojVar = aioj.LOG_SPEC_REVERSE_TELEPHONY_SYNC_EVENTS;
                        ailnVarA3.j(ellgVar5, aiojVar);
                        cnogVar = ((cnoh) this.r.m(new ejvr() { // from class: cnna
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                cnoh cnohVar = (cnoh) obj;
                                ekrg ekrgVar22 = cnoc.a;
                                cnoe cnoeVar = (cnoe) cnohVar.toBuilder();
                                cnog cnogVar3 = cnog.a;
                                cnof cnofVar = (cnof) cnogVar3.createBuilder();
                                cnog cnogVar4 = cnohVar.c;
                                if (cnogVar4 != null) {
                                    cnogVar3 = cnogVar4;
                                }
                                int i42 = cnogVar3.c + 1;
                                cnofVar.copyOnWrite();
                                ((cnog) cnofVar.instance).c = i42;
                                cnoeVar.a((cnog) cnofVar.build());
                                return (cnoh) cnoeVar.build();
                            }
                        })).c;
                        if (cnogVar == null) {
                        }
                        int i42 = cnogVar.c - 1;
                        if (i == i3) {
                            if (i != 2) {
                            }
                            ekrg ekrgVar22 = a;
                            ekrw ekrwVarH22 = ekrgVar22.h();
                            ekrz ekrzVar3 = eksq.a;
                            ekrwVarH22.X(ekrzVar3, "BugleRestore");
                            ((ekrd) ((ekrd) ekrwVarH22).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncConversations", 718, "ReverseTelephonySync.java")).q("Syncing conversations");
                            botb botbVarE3 = botm.e();
                            botbVarE3.A("syncConversations");
                            botbVarE3.i(new Function() { // from class: cnmt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    botl botlVar = (botl) obj;
                                    ekrg ekrgVar32 = cnoc.a;
                                    int iIntValue = botm.g().intValue();
                                    if (iIntValue < 49060) {
                                        dqru.x("awaiting_reverse_sync", iIntValue);
                                    }
                                    botlVar.ap(new dqty("conversations.awaiting_reverse_sync", 1, 1));
                                    return botlVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bopp boppVar2 = botm.c;
                            ellh ellhVar62 = ellhVar;
                            botbVarE3.e(new bosy(boppVar2.r, false), new bosy(boppVar2.a, false));
                            boprVar = (bopr) botbVarE3.b().p();
                            long j2 = 0;
                            while (boprVar.moveToNext()) {
                            }
                            boprVar.close();
                            ekrw ekrwVarH42 = ekrgVar22.h();
                            ekrwVarH42.X(ekrzVar3, "BugleRestore");
                            ((ekrd) ((ekrd) ekrwVarH42).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "syncMessages", 829, "ReverseTelephonySync.java")).q("Syncing messages");
                            brdr brdrVarD2 = MessagesTable.d();
                            brdrVarD2.A("syncMessages");
                            brdrVarD2.h(new Function() { // from class: cnnl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    brec brecVar = (brec) obj;
                                    ekrg ekrgVar32 = cnoc.a;
                                    brecVar.c();
                                    return brecVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bran branVar2 = MessagesTable.c;
                            brdrVarD2.d(new brdo(branVar2.i, false), new brdo(branVar2.a, false));
                            brapVar = (brap) brdrVarD2.b().p();
                            while (brapVar.moveToNext()) {
                            }
                            brapVar.close();
                            ellg ellgVar32 = (ellg) ellhVar62.createBuilder();
                            ellf ellfVar32 = ellf.TELEPHONY_REVERSE_SYNC_COMPLETED_EVENT;
                            ellgVar32.copyOnWrite();
                            ellh ellhVar72 = (ellh) ellgVar32.instance;
                            ellhVar72.j = ellfVar32.f11do;
                            ellhVar72.b |= 1;
                            n(ellgVar32, i, optional);
                            ((aimb) fcsuVar.b()).a().j(ellgVar32, aiojVar);
                            k();
                            ((cldx) this.y.b()).b();
                            ekrw ekrwVarH52 = ekrgVar22.h();
                            ekrwVarH52.X(ekrzVar3, "BugleRestore");
                            ((ekrd) ((ekrd) ekrwVarH52).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "reverseSyncInternal", 401, "ReverseTelephonySync.java")).t("Reverse sync completed. Sync Mode: %s", emgv.a(i));
                        }
                    }
                }
            } else {
                ekrw ekrwVarJ4 = ekrgVar.j();
                ekrwVarJ4.X(eksq.a, "BugleRestore");
                ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/telephony/ReverseTelephonySync", "reverseSyncInternal", 330, "ReverseTelephonySync.java")).q("Reverse sync cannot execute because there are no sync permissions");
                p(4, i, optional);
            }
        } finally {
            l();
        }
    }
}
