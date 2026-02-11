package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cogh implements cogi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater");
    public static final String[] b = {"_id", "chset"};
    public static final Uri c;
    public final fcsu d;
    public final fdjx e;
    public final fcsu f;
    public final Context g;
    public final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Uri uri = Uri.parse("content://mms/part");
        uri.getClass();
        c = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cogh(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fdjx fdjxVar, fcsu fcsuVar4, Context context, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fdjxVar.getClass();
        fcsuVar4.getClass();
        context.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        this.d = fcsuVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
        this.e = fdjxVar;
        this.f = fcsuVar4;
        this.g = context;
        this.k = fcsuVar5;
        this.h = fcsuVar6;
        this.l = fcsuVar7;
        this.m = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r16v0, types: [cogh] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, MessagesTable.BindData bindData, long j, fcxy fcxyVar) throws Throwable {
        cofo cofoVar;
        ConversationIdType conversationIdType2;
        Object obj;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        long j2 = j;
        if (fcxyVar instanceof cofo) {
            cofoVar = (cofo) fcxyVar;
            int i = cofoVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofoVar.f = i - Integer.MIN_VALUE;
            } else {
                cofoVar = new cofo(this, fcxyVar);
            }
        }
        cofo cofoVar2 = cofoVar;
        Object obj2 = cofoVar2.d;
        fcyl fcylVar = fcyl.a;
        int i2 = cofoVar2.f;
        if (i2 == 0) {
            fctl.b(obj2);
            conversationIdType2 = conversationIdType;
            cofoVar2.a = conversationIdType2;
            obj = bindData;
            cofoVar2.b = obj;
            cofoVar2.c = j2;
            cofoVar2.f = 1;
            if (g(j2, cofoVar2) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                j2 = cofoVar2.c;
                ?? r4 = (List) cofoVar2.a;
                fctl.b(obj2);
                arrayList2 = r4;
                arrayList = arrayList2;
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
                return fctx.a;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = cofoVar2.c;
            Iterator it2 = (Iterator) cofoVar2.a;
            fctl.b(obj2);
            it = it2;
            while (it.hasNext()) {
                String strV = ((ParticipantsTable.BindData) it.next()).V();
                if (strV == null) {
                    strV = "ʼUNKNOWN_SENDER!ʼ";
                }
                cofoVar2.a = it;
                cofoVar2.b = null;
                cofoVar2.c = j2;
                cofoVar2.f = 3;
                if (b(j2, strV, 130, cofoVar2) == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        j2 = cofoVar2.c;
        obj = cofoVar2.b;
        ConversationIdType conversationIdType3 = (ConversationIdType) cofoVar2.a;
        fctl.b(obj2);
        conversationIdType2 = conversationIdType3;
        List listK = ((bakt) this.k.b()).K(conversationIdType2);
        fcsu fcsuVar = this.l;
        MessagesTable.BindData bindData2 = (MessagesTable.BindData) obj;
        Optional optionalOfNullable = Optional.ofNullable(((bbca) fcsuVar.b()).b(bindData2.Z()));
        if (optionalOfNullable.isEmpty() || ((ParticipantsTable.BindData) optionalOfNullable.get()).V() == null) {
            Stream stream = Collection.EL.stream(listK);
            final fdap fdapVar = new fdap() { // from class: cofl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    ParticipantsTable.BindData bindData3 = (ParticipantsTable.BindData) obj3;
                    ekrg ekrgVar = cogh.a;
                    bindData3.getClass();
                    return Boolean.valueOf(bindData3.r() != -2);
                }
            };
            optionalOfNullable = stream.filter(new Predicate() { // from class: cofm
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
                public final boolean test(Object obj3) {
                    ekrg ekrgVar = cogh.a;
                    return ((Boolean) fdapVar.invoke(obj3)).booleanValue();
                }
            }).findFirst();
            optionalOfNullable.getClass();
        }
        final fdap fdapVar2 = new fdap() { // from class: cofc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj3) {
                ekrg ekrgVar = cogh.a;
                return ((ParticipantsTable.BindData) obj3).V();
            }
        };
        String str = (String) optionalOfNullable.map(new Function() { // from class: cofd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                ekrg ekrgVar = cogh.a;
                return fdapVar2.invoke(obj3);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(null);
        ParticipantsTable.BindData bindDataB = ((bbca) fcsuVar.b()).b(bindData2.aa());
        listK.getClass();
        arrayList = new ArrayList();
        for (Object obj3 : listK) {
            ParticipantsTable.BindData bindData3 = (ParticipantsTable.BindData) obj3;
            if (!fdbq.f(bindData3.R(), str)) {
                if (!fdbq.f(bindData3.R(), bindDataB != null ? bindDataB.R() : null)) {
                    arrayList.add(obj3);
                }
            }
        }
        if (optionalOfNullable.isPresent() && ((ParticipantsTable.BindData) optionalOfNullable.get()).V() != null) {
            String strV2 = ((ParticipantsTable.BindData) optionalOfNullable.get()).V();
            strV2.getClass();
            cofoVar2.a = arrayList;
            cofoVar2.b = null;
            cofoVar2.c = j2;
            cofoVar2.f = 2;
            if (b(j2, strV2, 151, cofoVar2) != fcylVar) {
                arrayList2 = arrayList;
                arrayList = arrayList2;
            }
            return fcylVar;
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, String str, int i, fcxy fcxyVar) throws Throwable {
        cofp cofpVar;
        if (fcxyVar instanceof cofp) {
            cofpVar = (cofp) fcxyVar;
            int i2 = cofpVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cofpVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cofpVar = new cofp(this, fcxyVar);
            }
        }
        Object objC = cofpVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cofpVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            final ContentValues contentValues = new ContentValues();
            contentValues.put("address", str);
            contentValues.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, new Integer(i));
            contentValues.put("charset", new Integer(106));
            egxv egxvVar = (egxv) this.d.b();
            final Uri uri = Uri.parse(a.A(j, "content://mms/", "/addr"));
            ListenableFuture listenableFutureC = egxvVar.c(new egxu() { // from class: egxp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.egxu
                public final Object a(egrq egrqVar) {
                    return egrqVar.d(uri, contentValues);
                }
            });
            cofpVar.c = 1;
            objC = fdxs.c(listenableFutureC, cofpVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cofq cofqVar;
        if (fcxyVar instanceof cofq) {
            cofqVar = (cofq) fcxyVar;
            int i = cofqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofqVar.c = i - Integer.MIN_VALUE;
            } else {
                cofqVar = new cofq(this, fcxyVar);
            }
        }
        Object objHJ = cofqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cofqVar.c;
        if (i2 == 0) {
            fctl.b(objHJ);
            String str = String.format(Locale.US, "%s IS NOT NULL AND %s != 0", Arrays.copyOf(new Object[]{"chset", "chset"}, 2));
            str.getClass();
            fcyh fcyhVarB = auus.b(((egxv) this.d.b()).b(c, new String[]{"DISTINCT chset"}, str, null, null), this.e);
            cofqVar.c = 1;
            objHJ = ((fdme) fcyhVarB).hJ(cofqVar);
            if (objHJ == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objHJ);
        }
        Closeable closeable = (Closeable) objHJ;
        try {
            Cursor cursor = (Cursor) closeable;
            cursor.getClass();
            while (cursor.moveToNext()) {
                String string = cursor.getString(0);
                string.getClass();
                ((ains) this.j.b()).e("Bugle.Telephony.Parts.Charset.Counts", Integer.parseInt(string));
            }
            fczl.a(closeable, null);
            return fctx.a;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:35:0x0159) to fix multi-entry loop: BACK_EDGE: B:35:0x0159 -> B:17:0x0060 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0060 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00da, code lost:
    
        if (a(r1, r2, r3, r5) == r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0156, code lost:
    
        if (i((android.net.Uri) r4, r2, r5) == r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0158, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
    
        r12 = r10;
        r11 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Cursor cursor, fcxy fcxyVar) throws Throwable {
        cofr cofrVar;
        Cursor cursor2;
        cofr cofrVar2;
        LinkedHashMap linkedHashMap;
        Object obj;
        final ConversationIdType conversationIdType;
        if (fcxyVar instanceof cofr) {
            cofrVar = (cofr) fcxyVar;
            int i = cofrVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofrVar.f = i - Integer.MIN_VALUE;
            } else {
                cofrVar = new cofr(this, fcxyVar);
            }
        }
        Object obj2 = cofrVar.d;
        Object obj3 = fcyl.a;
        int i2 = cofrVar.f;
        int i3 = 1;
        String str = "TelephonyDatabaseUpdater.kt";
        if (i2 == 0) {
            fctl.b(obj2);
            cursor2 = cursor;
            cofrVar2 = cofrVar;
            linkedHashMap = new LinkedHashMap();
        } else if (i2 == 1) {
            conversationIdType = cofrVar.g;
            obj = cofrVar.c;
            Object obj4 = cofrVar.b;
            Object obj5 = cofrVar.a;
            fctl.b(obj2);
            linkedHashMap = obj4;
            cofrVar2 = cofrVar;
            cursor2 = obj5;
            if (conversationIdType.b()) {
                final fdap fdapVar = new fdap() { // from class: cofe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj6) {
                        ((ConversationIdType) obj6).getClass();
                        return ((avmr) this.a.h.b()).a(conversationIdType);
                    }
                };
                Object objComputeIfAbsent = Map.EL.computeIfAbsent(linkedHashMap, conversationIdType, new Function() { // from class: coff
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj6) {
                        ekrg ekrgVar = cogh.a;
                        return fdapVar.invoke(obj6);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                objComputeIfAbsent.getClass();
                ContentValues contentValues = new ContentValues();
                String str2 = str;
                contentValues.put("thread_id", new Integer((int) ((cnqj) objComputeIfAbsent).a()));
                obj.getClass();
                cofrVar2.a = cursor2;
                cofrVar2.b = linkedHashMap;
                cofrVar2.c = null;
                cofrVar2.g = null;
                cofrVar2.f = 2;
            } else {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "processIncomingMmsMessagesInThreadZero", 242, str)).t("Conversation not found for MMS. Skipping thread Id update: %s", obj);
                str = str;
                i3 = 1;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj6 = cofrVar.b;
            Object obj7 = cofrVar.a;
            fctl.b(obj2);
            cofrVar2 = cofrVar;
            linkedHashMap = obj6;
            cursor2 = obj7;
        }
        if (!cursor2.moveToNext()) {
            long j = cursor2.getLong(0);
            final Uri uriBuild = Telephony.Mms.CONTENT_URI.buildUpon().appendPath(String.valueOf(j)).build();
            uriBuild.getClass();
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("getMessageByUri");
            brdrVarD.h(new Function() { // from class: cofi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj8) {
                    brec brecVar = (brec) obj8;
                    ekrg ekrgVar = cogh.a;
                    brecVar.aa(uriBuild);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarZ = brdrVarD.b().z();
            ekgbVarZ.getClass();
            MessagesTable.BindData bindData = (MessagesTable.BindData) fcva.N(ekgbVarZ);
            ConversationIdType conversationIdTypeD = bindData.D();
            if (conversationIdTypeD == null) {
                conversationIdTypeD = barn.a;
            }
            if (((cmmn) ((cmqj) this.f.b()).ai(uriBuild)).b.isEmpty()) {
                bindData.getClass();
                cofrVar2.a = cursor2;
                cofrVar2.b = linkedHashMap;
                cofrVar2.c = uriBuild;
                cofrVar2.g = conversationIdTypeD;
                cofrVar2.f = i3;
            } else {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "processIncomingMmsMessagesInThreadZero", 233, str)).t("TO destination is set for the given message. Skipping ADDR destination update: %s", uriBuild);
            }
            conversationIdType = conversationIdTypeD;
            obj = uriBuild;
            cursor2 = cursor2;
            if (conversationIdType.b()) {
            }
            if (!cursor2.moveToNext()) {
                return fctx.a;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Cursor cursor, fcxy fcxyVar) throws Throwable {
        cofs cofsVar;
        LinkedHashMap linkedHashMap;
        final ConversationIdType conversationIdTypeD;
        if (fcxyVar instanceof cofs) {
            cofsVar = (cofs) fcxyVar;
            int i = cofsVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofsVar.e = i - Integer.MIN_VALUE;
            } else {
                cofsVar = new cofs(this, fcxyVar);
            }
        }
        Object obj = cofsVar.c;
        Object obj2 = fcyl.a;
        int i2 = cofsVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            linkedHashMap = new LinkedHashMap();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = cofsVar.b;
            Object obj4 = cofsVar.a;
            fctl.b(obj);
            linkedHashMap = obj3;
            cursor = obj4;
        }
        while (cursor.moveToNext()) {
            final Uri uriBuild = Telephony.Mms.CONTENT_URI.buildUpon().appendPath(String.valueOf(cursor.getLong(0))).build();
            uriBuild.getClass();
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("getConversationIdByUri");
            brdrVarD.h(new Function() { // from class: cofb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj5) {
                    brec brecVar = (brec) obj5;
                    ekrg ekrgVar = cogh.a;
                    brecVar.aa(uriBuild);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            MessagesTable.BindData bindData = (MessagesTable.BindData) brdrVarD.b().l();
            if (bindData == null || (conversationIdTypeD = bindData.D()) == null) {
                conversationIdTypeD = barn.a;
            }
            if (conversationIdTypeD.b()) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "processOutgoingMmsMessagesInThreadZero", 172, "TelephonyDatabaseUpdater.kt")).t("Conversation not found for MMS. Skipping thread Id update: %s", uriBuild);
            } else {
                final fdap fdapVar = new fdap() { // from class: cofg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj5) {
                        ((ConversationIdType) obj5).getClass();
                        return ((avmr) this.a.h.b()).a(conversationIdTypeD);
                    }
                };
                Object objComputeIfAbsent = Map.EL.computeIfAbsent(linkedHashMap, conversationIdTypeD, new Function() { // from class: cofh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj5) {
                        ekrg ekrgVar = cogh.a;
                        return fdapVar.invoke(obj5);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                objComputeIfAbsent.getClass();
                ContentValues contentValues = new ContentValues();
                contentValues.put("thread_id", new Integer((int) ((cnqj) objComputeIfAbsent).a()));
                cofsVar.a = cursor;
                cofsVar.b = linkedHashMap;
                cofsVar.e = 1;
                if (i(uriBuild, contentValues, cofsVar) == obj2) {
                    return obj2;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Cursor cursor, fcxy fcxyVar) throws Throwable {
        coft coftVar;
        LinkedHashMap linkedHashMap;
        if (fcxyVar instanceof coft) {
            coftVar = (coft) fcxyVar;
            int i = coftVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                coftVar.e = i - Integer.MIN_VALUE;
            } else {
                coftVar = new coft(this, fcxyVar);
            }
        }
        Object obj = coftVar.c;
        Object obj2 = fcyl.a;
        int i2 = coftVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            linkedHashMap = new LinkedHashMap();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = coftVar.b;
            Object obj4 = coftVar.a;
            fctl.b(obj);
            linkedHashMap = obj3;
            cursor = obj4;
        }
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            String string = cursor.getString(1);
            string.getClass();
            final cofn cofnVar = new cofn(j, string);
            String str = cofnVar.b;
            final fdap fdapVar = new fdap() { // from class: cofj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj5) {
                    ((String) obj5).getClass();
                    cogh coghVar = this.a;
                    return cnqj.b(((cmqj) coghVar.f.b()).f(coghVar.g, cmmo.g, cofnVar.b));
                }
            };
            Object objComputeIfAbsent = Map.EL.computeIfAbsent(linkedHashMap, str, new Function() { // from class: cofk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj5) {
                    ekrg ekrgVar = cogh.a;
                    return fdapVar.invoke(obj5);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            objComputeIfAbsent.getClass();
            Uri uriBuild = Telephony.Sms.CONTENT_URI.buildUpon().appendPath(String.valueOf(cofnVar.a)).build();
            ContentValues contentValues = new ContentValues();
            contentValues.put("thread_id", new Integer((int) ((cnqj) objComputeIfAbsent).a()));
            uriBuild.getClass();
            coftVar.a = cursor;
            coftVar.b = linkedHashMap;
            coftVar.e = 1;
            if (i(uriBuild, contentValues, coftVar) == obj2) {
                return obj2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(long j, fcxy fcxyVar) throws Throwable {
        cofu cofuVar;
        if (fcxyVar instanceof cofu) {
            cofuVar = (cofu) fcxyVar;
            int i = cofuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofuVar.c = i - Integer.MIN_VALUE;
            } else {
                cofuVar = new cofu(this, fcxyVar);
            }
        }
        Object objC = cofuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cofuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            egxv egxvVar = (egxv) this.d.b();
            final Uri uri = Uri.parse(a.A(j, "content://mms/", "/addr"));
            ListenableFuture listenableFutureC = egxvVar.c(new egxu() { // from class: egxs
                public final /* synthetic */ String b = "type != 137";

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.egxu
                public final Object a(egrq egrqVar) {
                    return Integer.valueOf(egrqVar.a(uri, this.b, null));
                }
            });
            cofuVar.c = 1;
            objC = fdxs.c(listenableFutureC, cofuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d4 -> B:23:0x00d6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(List list, fcxy fcxyVar) throws Throwable {
        cofv cofvVar;
        Iterator it;
        ContentValues contentValues;
        int i;
        if (fcxyVar instanceof cofv) {
            cofvVar = (cofv) fcxyVar;
            int i2 = cofvVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cofvVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cofvVar = new cofv(this, fcxyVar);
            }
        }
        Object obj = cofvVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = cofvVar.e;
        if (i3 == 0) {
            fctl.b(obj);
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleTelephony");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "updateCharsets", 454, "TelephonyDatabaseUpdater.kt")).q("Initiating MMS parts update");
            if (list.size() == 0) {
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleTelephony");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "updateCharsets", 456, "TelephonyDatabaseUpdater.kt")).q("No charsets to update.");
                return fctx.a;
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("chset", new Integer(106));
            it = list.iterator();
            contentValues = contentValues2;
            i = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cofvVar.b;
            String str = cofvVar.g;
            Object obj2 = cofvVar.a;
            contentValues = cofvVar.f;
            fctl.b(obj);
            Iterator it2 = obj2;
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleTelephony");
            ekrd ekrdVar = (ekrd) ekrwVarH3;
            ekrdVar.V(10, TimeUnit.SECONDS);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "updateCharsets", 472, "TelephonyDatabaseUpdater.kt")).t("Updated MMS part charset for message [%s]", str);
            i++;
            it = it2;
            if (it.hasNext()) {
                str = (String) it.next();
                ListenableFuture listenableFutureG = ((egxv) this.d.b()).g(Uri.parse(c + "/" + str), contentValues, "chset IS NULL OR chset == 0");
                cofvVar.f = contentValues;
                cofvVar.a = it;
                cofvVar.g = str;
                cofvVar.b = i;
                cofvVar.e = 1;
                it2 = it;
                if (fdxs.c(listenableFutureG, cofvVar) == fcylVar) {
                    return fcylVar;
                }
                ekrw ekrwVarH32 = a.h();
                ekrwVarH32.X(eksq.a, "BugleTelephony");
                ekrd ekrdVar2 = (ekrd) ekrwVarH32;
                ekrdVar2.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "updateCharsets", 472, "TelephonyDatabaseUpdater.kt")).t("Updated MMS part charset for message [%s]", str);
                i++;
                it = it2;
                if (it.hasNext()) {
                    ekrw ekrwVarH4 = a.h();
                    ekrwVarH4.X(eksq.a, "BugleTelephony");
                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "updateCharsets", 475, "TelephonyDatabaseUpdater.kt")).r("MMS parts update completed. Updated [%s] rows", i);
                    return fctx.a;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Uri uri, ContentValues contentValues, fcxy fcxyVar) throws Throwable {
        cofw cofwVar;
        if (fcxyVar instanceof cofw) {
            cofwVar = (cofw) fcxyVar;
            int i = cofwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofwVar.c = i - Integer.MIN_VALUE;
            } else {
                cofwVar = new cofw(this, fcxyVar);
            }
        }
        Object objC = cofwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cofwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureG = ((egxv) this.d.b()).g(uri, contentValues, null);
            cofwVar.c = 1;
            objC = fdxs.c(listenableFutureG, cofwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (l(r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        cofx cofxVar;
        if (fcxyVar instanceof cofx) {
            cofxVar = (cofx) fcxyVar;
            int i = cofxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofxVar.c = i - Integer.MIN_VALUE;
            } else {
                cofxVar = new cofx(this, fcxyVar);
            }
        }
        Object obj = cofxVar.a;
        Object obj2 = fcyl.a;
        int i2 = cofxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cofxVar.c = 1;
            if (k(cofxVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        cofxVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x002c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [cogh] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        cofy cofyVar;
        Closeable closeable;
        ?? r1;
        Closeable closeable2;
        Throwable th;
        if (fcxyVar instanceof cofy) {
            cofyVar = (cofy) fcxyVar;
            int i = cofyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cofyVar.d = i - Integer.MIN_VALUE;
            } else {
                cofyVar = new cofy(this, fcxyVar);
            }
        }
        Object objHJ = cofyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cofyVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objHJ);
                fcyh fcyhVarB = auus.b(((egxv) this.d.b()).b(Telephony.Mms.Inbox.CONTENT_URI, new String[]{"_id"}, "thread_id == 0", null, null), this.e);
                cofyVar.d = 1;
                objHJ = ((fdme) fcyhVarB).hJ(cofyVar);
                if (objHJ != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1 = cofyVar.a;
                try {
                    fctl.b(objHJ);
                    closeable2 = r1;
                    fczl.a(closeable2, null);
                    return fctx.a;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(r1, th);
                        throw th3;
                    }
                }
            }
            fctl.b(objHJ);
            Cursor cursor = (Cursor) closeable;
            cursor.getClass();
            cofyVar.a = closeable;
            cofyVar.d = 2;
            if (d(cursor, cofyVar) != fcylVar) {
                closeable2 = closeable;
                fczl.a(closeable2, null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
            r1 = closeable;
            th = th;
            throw th;
        }
        closeable = (Closeable) objHJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x002c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [cogh] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        cogb cogbVar;
        Closeable closeable;
        ?? r1;
        Closeable closeable2;
        Throwable th;
        if (fcxyVar instanceof cogb) {
            cogbVar = (cogb) fcxyVar;
            int i = cogbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cogbVar.d = i - Integer.MIN_VALUE;
            } else {
                cogbVar = new cogb(this, fcxyVar);
            }
        }
        Object objHJ = cogbVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cogbVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objHJ);
                fcyh fcyhVarB = auus.b(((egxv) this.d.b()).b(Telephony.Mms.Sent.CONTENT_URI, new String[]{"_id"}, "thread_id == 0", null, null), this.e);
                cogbVar.d = 1;
                objHJ = ((fdme) fcyhVarB).hJ(cogbVar);
                if (objHJ != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1 = cogbVar.a;
                try {
                    fctl.b(objHJ);
                    closeable2 = r1;
                    fczl.a(closeable2, null);
                    return fctx.a;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(r1, th);
                        throw th3;
                    }
                }
            }
            fctl.b(objHJ);
            Cursor cursor = (Cursor) closeable;
            cursor.getClass();
            cogbVar.a = closeable;
            cogbVar.d = 2;
            if (e(cursor, cogbVar) != fcylVar) {
                closeable2 = closeable;
                fczl.a(closeable2, null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
            r1 = closeable;
            th = th;
            throw th;
        }
        closeable = (Closeable) objHJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x002c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [cogh] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(fcxy fcxyVar) throws Throwable {
        coge cogeVar;
        Closeable closeable;
        ?? r1;
        Closeable closeable2;
        Throwable th;
        if (fcxyVar instanceof coge) {
            cogeVar = (coge) fcxyVar;
            int i = cogeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cogeVar.d = i - Integer.MIN_VALUE;
            } else {
                cogeVar = new coge(this, fcxyVar);
            }
        }
        Object objHJ = cogeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cogeVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objHJ);
                fcyh fcyhVarB = auus.b(((egxv) this.d.b()).b(Telephony.Sms.CONTENT_URI, new String[]{"_id", "address"}, "thread_id == 0", null, null), this.e);
                cogeVar.d = 1;
                objHJ = ((fdme) fcyhVarB).hJ(cogeVar);
                if (objHJ != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1 = cogeVar.a;
                try {
                    fctl.b(objHJ);
                    closeable2 = r1;
                    fczl.a(closeable2, null);
                    return fctx.a;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(r1, th);
                        throw th3;
                    }
                }
            }
            fctl.b(objHJ);
            Cursor cursor = (Cursor) closeable;
            cursor.getClass();
            cogeVar.a = closeable;
            cogeVar.d = 2;
            if (f(cursor, cogeVar) != fcylVar) {
                closeable2 = closeable;
                fczl.a(closeable2, null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
            r1 = closeable;
            th = th;
            throw th;
        }
        closeable = (Closeable) objHJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n() {
        if (((cnmc) this.i.b()).a()) {
            return;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleTelephony");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "checkTelephonyPermissions", 359, "TelephonyDatabaseUpdater.kt")).q("Insufficient permissions to update Telephony. Skipping update job.");
        throw new coer();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cogi
    public final void o() {
        n();
        auvw.k(this.e, null, null, new cogg(this, null), 3);
    }
}
