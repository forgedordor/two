package defpackage;

import android.content.ContentValues;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auue {
    private static final cqce b = cqce.g("BugleDataModel", "CloudSyncDatabaseOperations");
    public final fcsu a;
    private final dqsn c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auue(fcsu fcsuVar, dqsn dqsnVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.a = fcsuVar;
        this.c = dqsnVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ConversationIdType a(final String str) {
        ConversationIdType conversationIdTypeH;
        eieu eieuVarK = eiiy.k("CloudSyncDatabaseOperations#getExistingCloudSyncConversation");
        try {
            cqaz.h();
            botb botbVarE = botm.e();
            botbVarE.A("getExistingCloudSyncConversation");
            botbVarE.s();
            botbVarE.g(new Function() { // from class: auuc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bopp) obj).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.i(new Function() { // from class: auud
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
                    botlVar.M(1);
                    int iIntValue = botm.g().intValue();
                    if (iIntValue < 8500) {
                        dqru.x("participant_id_list", iIntValue);
                    }
                    botlVar.ap(new dqpj("conversations.participant_id_list", 1, String.valueOf(str)));
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bopr boprVar = (bopr) botbVarE.b().p();
            try {
                if (boprVar.moveToFirst()) {
                    if (boprVar.getCount() != 1) {
                        cqbd cqbdVarE = b.e();
                        cqbdVarE.I("Unexpected cursor size:");
                        cqbdVarE.G(boprVar.getCount());
                        cqbdVarE.s(new Throwable());
                    }
                    conversationIdTypeH = boprVar.h();
                } else {
                    conversationIdTypeH = barn.a;
                }
                boprVar.close();
                eieuVarK.close();
                return conversationIdTypeH;
            } finally {
            }
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final ConversationIdType b(bvdk bvdkVar, List list) {
        eieu eieuVarK = eiiy.k("CloudSyncDatabaseOperations#getOrCreateCloudSyncConversation");
        try {
            ecem.b();
            String strC = c(list);
            ConversationIdType conversationIdTypeA = a(strC);
            if (conversationIdTypeA.b()) {
                conversationIdTypeA = ((bakt) this.e.b()).aq(-1L, bvdkVar, list, 1, strC, -1L);
            }
            eieuVarK.close();
            return conversationIdTypeA;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(List list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = ((bbca) this.d.b()).i((ParticipantsTable.BindData) list.get(i));
        }
        Arrays.sort(strArr);
        return TextUtils.join(",", strArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(ConversationIdType conversationIdType, cnqj cnqjVar) {
        eieu eieuVarK = eiiy.k("CloudSyncDatabaseOperations#isCloudSyncConversation");
        try {
            boolean z = false;
            if (cnqjVar.d()) {
                if (((bakt) this.e.b()).b(conversationIdType) == 1) {
                    z = true;
                }
            }
            eieuVarK.close();
            return z;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(final String str, final Bundle bundle, final MessageCoreData messageCoreData) {
        return ((Boolean) this.c.c("CloudSyncDatabaseOperations#updateMessageWithCloudSyncId", new ejxr() { // from class: auub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Bundle bundle2 = bundle;
                boolean z = false;
                boolean z2 = bundle2.getBoolean("com.google.android.apps.messaging.cloudsync.extra.READ", false);
                boolean z3 = z2 || bundle2.getBoolean("com.google.android.apps.messaging.cloudsync.extra.NOTIFIED", false);
                if (z2 || z3) {
                    final String str2 = str;
                    String[] strArr = MessagesTable.a;
                    brdu brduVar = new brdu();
                    brduVar.ap("updateMessageWithCloudSyncIdInternal");
                    brduVar.X(new Function() { // from class: auua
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
                            brecVar.d(str2);
                            return brecVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    if (z2) {
                        brduVar.F(true);
                    }
                    brduVar.v(true);
                    bundle2.getBoolean("com.google.android.apps.messaging.cloudsync.extra.NOTIFIED");
                    bundle2.getBoolean("com.google.android.apps.messaging.cloudsync.extra.READ");
                    boolean z4 = cqca.b;
                    if (brduVar.b().e() > 0) {
                        MessageCoreData messageCoreData2 = messageCoreData;
                        ((bxlc) this.a.a.b()).l(messageCoreData2.A(), messageCoreData2.C(), (String[]) new ContentValues(brduVar.b().a).keySet().toArray(new String[0]));
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:6:0x0022, B:8:0x0032, B:9:0x0035, B:21:0x0082, B:22:0x0086, B:31:0x0097, B:30:0x0094, B:27:0x008f, B:10:0x0059, B:12:0x005f, B:13:0x0064, B:15:0x006a, B:17:0x0070, B:18:0x0074, B:20:0x007a), top: B:40:0x0022, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String[] f(ConversationIdType conversationIdType, brdv brdvVar) {
        String[] strArr;
        if (brdvVar == null) {
            String[] strArr2 = MessagesTable.a;
            brec brecVar = new brec();
            brecVar.ar(new dqxl("1", new Object[0]));
            brdvVar = new brdv(brecVar);
        }
        eieu eieuVarK = eiiy.k("CloudSyncDatabaseOperations#getMessageCloudSyncIds");
        try {
            String[] strArr3 = MessagesTable.a;
            brec brecVar2 = new brec();
            brecVar2.e();
            if (!conversationIdType.b()) {
                brecVar2.m(conversationIdType);
            }
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("+getMessageCloudSyncIds");
            brdrVarD.f(new Function() { // from class: autz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bran) obj).B;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.g(brecVar2);
            brdrVarD.k(brdvVar);
            brdrVarD.s();
            brap brapVar = (brap) brdrVarD.b().p();
            try {
                if (brapVar.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (brapVar.moveToNext()) {
                        String strD = brapVar.D();
                        if (strD != null) {
                            arrayList.add(strD);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        brapVar.close();
                        strArr = null;
                    } else {
                        strArr = (String[]) arrayList.toArray(new String[0]);
                        brapVar.close();
                    }
                }
                eieuVarK.close();
                return strArr;
            } finally {
            }
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
