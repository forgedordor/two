package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxkp {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/participantrefresh/ParticipantRefresh");
    static final cczi b = cdag.h(cdag.b, "disable_logging_participant_refresh", false);
    static final dzfh c = new dzfh("ParticipantRefreshFromContactsLatency");
    public static final cqce d = cqce.g("BugleDataModel", "ParticipantRefresh");
    public static final bsbm e;
    private final Context A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    public final fcsu f;
    public final fcsu g;
    public final dqsn h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public final fcsu r;
    public final fcsu s;
    public final fcsu t;
    public final fcsu u;
    public final fcsu v;
    public final fcsu w;
    public final eosc x;
    private final fcsu y;
    private final bxko z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cdag.h(cdag.b, "enable_overriding_normalized_destination_only_with_valid_destination", true);
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("SELF_PARTICIPANTS_WITH_INVALID_SIM_SLOT_ID_QUERY");
        bsboVarE.c(ParticipantsTable.c.a);
        bsboVarE.h(new Function() { // from class: bxkb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                ekrg ekrgVar = bxkp.a;
                bsbxVar.u(-1);
                bsbxVar.x();
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        e = bsboVarE.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxkp(fcsu fcsuVar, bxko bxkoVar, fcsu fcsuVar2, Context context, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, dqsn dqsnVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, eosc eoscVar, fcsu fcsuVar21) {
        this.y = fcsuVar;
        this.z = bxkoVar;
        this.f = fcsuVar2;
        this.A = context;
        this.B = fcsuVar3;
        this.C = fcsuVar4;
        this.g = fcsuVar5;
        this.h = dqsnVar;
        this.i = fcsuVar6;
        this.j = fcsuVar8;
        this.k = fcsuVar7;
        this.l = fcsuVar9;
        this.m = fcsuVar10;
        this.n = fcsuVar11;
        this.o = fcsuVar12;
        this.p = fcsuVar13;
        this.q = fcsuVar14;
        this.r = fcsuVar15;
        this.s = fcsuVar16;
        this.t = fcsuVar17;
        this.u = fcsuVar18;
        this.v = fcsuVar19;
        this.w = fcsuVar20;
        this.x = eoscVar;
        this.D = fcsuVar21;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a() {
        bxko bxkoVar = this.z;
        if (bxkoVar.c.compareAndSet(false, true)) {
            d.p("ContactContentObserver initialize");
            bxkoVar.a.getContentResolver().registerContentObserver(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, true, bxkoVar);
            bxkoVar.b.set(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final ParticipantsTable.BindData bindData) {
        final bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("ParticipantRefresh#updateParticipant");
        bsbsVarF.H(bindData.T());
        bsbsVarF.n(bindData.u());
        bsbsVarF.B(bindData.S());
        bsbsVarF.v(bindData.Q());
        bsbsVarF.t(bindData.P());
        bsbsVarF.M(bindData.x());
        bsbsVarF.j(bbax.a(bindData).b);
        bsbsVarF.s(bbax.a(bindData).c);
        bsbsVarF.I(bindData.p());
        bsbsVarF.l(bindData.N());
        bsbsVarF.N(bindData.V());
        bsbsVarF.R(bindData.W());
        bsbsVarF.q(bindData.v());
        bsbsVarF.G(bindData.y());
        bsbsVarF.J(bindData.G());
        bsbsVarF.F(bindData.F());
        if (bbdl.k(bindData)) {
            bsbsVarF.r(bindData.O());
        }
        final String strR = bindData.R();
        if (strR != null) {
            this.h.d("ParticipantRefresh#updateParticipant", new Runnable() { // from class: bxkc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    int size;
                    boolean zBooleanValue = ((Boolean) ((cczi) bbcb.b.get()).e()).booleanValue();
                    bxkp bxkpVar = this.a;
                    bsbs bsbsVar = bsbsVarF;
                    final String str = strR;
                    if (zBooleanValue) {
                        bbcx bbcxVar = bbdl.k(bindData) ? bbcx.h : bbcx.i;
                        bbce bbceVar = (bbce) bxkpVar.o.b();
                        bsbsVar.U(new Function() { // from class: bxkl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bsbx bsbxVar = (bsbx) obj;
                                ekrg ekrgVar = bxkp.a;
                                bsbxVar.k(str);
                                return bsbxVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bsbsVar.am();
                        size = bbceVar.b(bsbsVar, bbcxVar);
                    } else if (((Boolean) ((cczi) bbcb.a.get()).e()).booleanValue()) {
                        bbce bbceVar2 = (bbce) bxkpVar.o.b();
                        bsbsVar.U(new Function() { // from class: bxkm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bsbx bsbxVar = (bsbx) obj;
                                ekrg ekrgVar = bxkp.a;
                                bsbxVar.k(str);
                                return bsbxVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bsbsVar.am();
                        size = bbceVar2.a(bsbsVar.b());
                    } else {
                        bsbsVar.U(new Function() { // from class: bxkn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bsbx bsbxVar = (bsbx) obj;
                                ekrg ekrgVar = bxkp.a;
                                bsbxVar.k(str);
                                return bsbxVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bsbsVar.am();
                        size = bsbsVar.b().a().size();
                    }
                    String strConcat = size == 0 ? "No update made to participant: ".concat(str) : "Successfully updated participant: ".concat(str);
                    if (size != 1) {
                        bxkp.d.p(strConcat);
                        ((bbdg) bxkpVar.i.b()).a(4, 3);
                    } else {
                        bxkp.d.q(strConcat);
                        ((bbdg) bxkpVar.i.b()).a(4, 2);
                    }
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c() {
        fcsu fcsuVar = this.C;
        return ((crma) fcsuVar.b()).h() && ((crma) fcsuVar.b()).k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(ConversationIdType conversationIdType, SelfIdentityId selfIdentityId) {
        boolean zAk = ((bakt) this.y.b()).ak(conversationIdType, selfIdentityId);
        if (zAk) {
            ((bxlc) this.B.b()).d(conversationIdType);
        }
        avmn.a(this.A, conversationIdType, selfIdentityId);
        return zAk;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(final brvp brvpVar, final int i) {
        ajfx ajfxVar = (ajfx) this.D.b();
        dzfh dzfhVar = c;
        Supplier supplier = new Supplier() { // from class: bxju
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:132:0x0110 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0100 */
            /* JADX DEBUG: Type inference failed for r0v37. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
            /* JADX DEBUG: Type inference failed for r3v11. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
            /* JADX DEBUG: Type inference failed for r3v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
            /* JADX DEBUG: Type inference failed for r6v5. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
            /* JADX DEBUG: Type inference failed for r7v16. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x019a  */
            /* JADX WARN: Type inference failed for: r5v2, types: [int] */
            @Override // java.util.function.Supplier
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() throws Throwable {
                boolean z;
                Optional optionalEmpty;
                Object next;
                Optional optionalOf;
                bxkp bxkpVar = this.a;
                brvp brvpVar2 = brvpVar;
                long j = brvpVar2.q;
                String str = brvpVar2.f;
                boolean z2 = false;
                if (!TextUtils.isEmpty(str)) {
                    fcsu fcsuVar = bxkpVar.m;
                    alqm alqmVarQ = ((alrj) fcsuVar.b()).q(brvpVar2.a());
                    if (TextUtils.isEmpty(brvpVar2.g)) {
                        optionalEmpty = Optional.empty();
                        z = false;
                    } else {
                        long j2 = brvpVar2.q;
                        try {
                            try {
                                Cursor cursorM = ((cqiz) bxkpVar.f.b()).m(alqmVarQ);
                                try {
                                    int i2 = ekgb.d;
                                    final ekfw ekfwVar = new ekfw();
                                    while (cursorM != null && cursorM.moveToNext()) {
                                        int position = cursorM.getPosition();
                                        ejwl.m(position >= 0 && position < cursorM.getCount(), "Cursor position out of bounds!");
                                        String string = cursorM.getString(3);
                                        if (Objects.isNull(string)) {
                                            optionalOf = Optional.empty();
                                        } else {
                                            alqm alqmVarN = ((alrj) fcsuVar.b()).n(string);
                                            String string2 = cursorM.getString(1);
                                            long j3 = cursorM.getLong(0);
                                            String string3 = cursorM.getString(2);
                                            String string4 = cursorM.getString(6);
                                            if (string4 == null) {
                                                throw new NullPointerException("Null lookupKey");
                                            }
                                            optionalOf = Optional.of(new bxjk(alqmVarN, string2, j3, string3, string4));
                                        }
                                        optionalOf.ifPresent(new Consumer() { // from class: bxke
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj) {
                                                ekfwVar.h((bxjl) obj);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                    }
                                    ekgb ekgbVarG = ekfwVar.g();
                                    ekgbVarG.getClass();
                                    ekqh it = ekgbVarG.iterator();
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (it.hasNext()) {
                                            int iA = bxjm.a(j2, alqmVarQ, (bxjl) next);
                                            next = next;
                                            while (true) {
                                                Object next2 = it.next();
                                                z = z2;
                                                try {
                                                    int iA2 = bxjm.a(j2, alqmVarQ, (bxjl) next2);
                                                    int i3 = iA < iA2 ? iA2 : iA;
                                                    if (iA < iA2) {
                                                        next = next2;
                                                    }
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    z2 = z ? 1 : 0;
                                                    iA = i3;
                                                    next = next;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    Throwable th2 = th;
                                                    if (cursorM == null) {
                                                        throw th2;
                                                    }
                                                    try {
                                                        cursorM.close();
                                                        throw th2;
                                                    } catch (Throwable th3) {
                                                        th2.addSuppressed(th3);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        } else {
                                            z = false;
                                        }
                                    } else {
                                        z = false;
                                        next = null;
                                    }
                                    optionalEmpty = Optional.ofNullable((bxjl) next);
                                    if (cursorM != null) {
                                        cursorM.close();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z = false;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                z = false;
                                cqce cqceVar = bxkp.d;
                                Object[] objArr = new Object[1];
                                objArr[z ? 1 : 0] = alqmVarQ;
                                cqceVar.o(String.format("Catching SQLiteException encountered querying CP2 for MI: %s", objArr), e);
                                optionalEmpty = Optional.empty();
                                if (optionalEmpty.isEmpty()) {
                                }
                                return Boolean.valueOf(z2);
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            cqce cqceVar2 = bxkp.d;
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = alqmVarQ;
                            cqceVar2.o(String.format("Catching SQLiteException encountered querying CP2 for MI: %s", objArr2), e);
                            optionalEmpty = Optional.empty();
                            if (optionalEmpty.isEmpty()) {
                            }
                            return Boolean.valueOf(z2);
                        }
                    }
                    if (optionalEmpty.isEmpty()) {
                        if (j != -2 && j != -4) {
                            ((bbax) bxkpVar.n.b()).b(brvpVar2);
                            bxkp.d.p("No match contact, clear contact info");
                            fcsu fcsuVar2 = bxkpVar.q;
                            ((ains) fcsuVar2.b()).c("Bugle.Datamodel.ParticipantRefresh.RecipientsUnmatched.Count");
                            if (((crny) bxkpVar.u.b()).j().B()) {
                                ((ains) fcsuVar2.b()).c("Bugle.Datamodel.ParticipantRefresh.RecipientsUnmatchedRoaming.Count");
                            }
                            z2 = true;
                        }
                        z2 = z;
                    } else {
                        bxjl bxjlVar = (bxjl) optionalEmpty.get();
                        boolean z3 = (TextUtils.isEmpty(brvpVar2.r) || TextUtils.equals(bxjlVar.d(), brvpVar2.r)) ? z : true;
                        alqm alqmVarB = bxjlVar.b();
                        boolean z4 = (alqmVarQ.equals(alqmVarB) && TextUtils.equals(str, ((apzt) bxkpVar.t.b()).a() ? alqmVarQ.l() : alqmVarQ.o())) ? z : true;
                        if (z3 && z4) {
                            ((bbax) bxkpVar.n.b()).b(brvpVar2);
                            bxkp.d.p("Matched a different contact, clear contact info");
                            z2 = true;
                        } else {
                            String str2 = brvpVar2.m;
                            String str3 = brvpVar2.n;
                            Uri uri = brvpVar2.o;
                            String string5 = uri == null ? null : uri.toString();
                            long jA = bxjlVar.a();
                            boolean zEquals = TextUtils.equals(bxjlVar.c(), str2);
                            boolean zEquals2 = TextUtils.equals(bxjlVar.e(), string5);
                            String strJ = ((cqiz) bxkpVar.f.b()).j(bxjlVar.a());
                            boolean zEquals3 = TextUtils.equals(strJ, str3);
                            brvpVar2.k(alqmVarB.n());
                            String strE = bxjlVar.e();
                            if (jA == j && !z3 && zEquals && zEquals3 && zEquals2) {
                                z2 = z;
                            } else {
                                brvpVar2.l(bxjlVar.a());
                                brvpVar2.D(bxjlVar.d());
                                fcsu fcsuVar3 = bxkpVar.p;
                                ((chsl) fcsuVar3.b()).a(brvpVar2, strE);
                                chsl.b(brvpVar2, bxjlVar.c(), strJ);
                                if (TextUtils.isEmpty(bxjlVar.e())) {
                                    ((bbax) bxkpVar.n.b()).c(brvpVar2);
                                } else {
                                    ?? r5 = z;
                                    bbax.d(brvpVar2, new ParticipantColor(r5, bbax.a(brvpVar2.a()).b, r5));
                                }
                                aixq aixqVar = (aixq) bxkpVar.k.b();
                                ParticipantsTable.BindData bindDataA = brvpVar2.a();
                                int iE = aixq.e(aixqVar.c(((alrj) aixqVar.a.b()).t(bindDataA), bbbe.d(bindDataA)));
                                if (!((Boolean) bxkp.b.e()).booleanValue()) {
                                    int i4 = i;
                                    ellg ellgVar = (ellg) ellh.a.createBuilder();
                                    ellf ellfVar = ellf.BUGLE_CONTACTS_EVENT;
                                    ellgVar.copyOnWrite();
                                    ellh ellhVar = (ellh) ellgVar.instance;
                                    ellhVar.j = ellfVar.f11do;
                                    ellhVar.b |= 1;
                                    emtq emtqVar = (emtq) emtt.a.createBuilder();
                                    emtr emtrVar = (emtr) emts.a.createBuilder();
                                    emtrVar.copyOnWrite();
                                    emts emtsVar = (emts) emtrVar.instance;
                                    emtsVar.c = iE - 1;
                                    emtsVar.b |= 1;
                                    emtrVar.copyOnWrite();
                                    emts emtsVar2 = (emts) emtrVar.instance;
                                    emtsVar2.d = i4 - 1;
                                    emtsVar2.b |= 2;
                                    emts emtsVar3 = (emts) emtrVar.build();
                                    emtqVar.copyOnWrite();
                                    emtt emttVar = (emtt) emtqVar.instance;
                                    emtsVar3.getClass();
                                    emttVar.c = emtsVar3;
                                    emttVar.b = 1;
                                    emtt emttVar2 = (emtt) emtqVar.build();
                                    ellgVar.copyOnWrite();
                                    ellh ellhVar2 = (ellh) ellgVar.instance;
                                    emttVar2.getClass();
                                    ellhVar2.ay = emttVar2;
                                    ellhVar2.d |= 4194304;
                                    ((aill) bxkpVar.j.b()).j(ellgVar);
                                }
                                z2 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z2);
            }
        };
        dzub dzubVarD = ajfxVar.a.d();
        dzua dzuaVar = dzua.SUCCESS;
        try {
            try {
                Object obj = supplier.get();
                ajfxVar.a.f(dzubVarD, dzfhVar, null, dzuaVar);
                return ((Boolean) obj).booleanValue();
            } catch (RuntimeException e2) {
                dzuaVar = dzua.ERROR;
                throw e2;
            }
        } catch (Throwable th) {
            ajfxVar.a.f(dzubVarD, dzfhVar, null, dzuaVar);
            throw th;
        }
    }
}
