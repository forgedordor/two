package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bqit extends dqpd implements dqpf {
    public long a;
    public MessageIdType b;
    public cklv c;
    public MessageIdType d;
    public ckml e;
    public ckmb f;
    public ckmb g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bqit() {
        MessageIdType messageIdType = bary.a;
        this.b = messageIdType;
        this.d = messageIdType;
        this.e = ckml.b(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "MessageReactionsTable [_id: %s,\n  message_id: %s,\n  reactions_data: %s,\n  reacted_message_id: %s,\n  reaction: %s,\n  applied_reaction: %s,\n  animation_effect: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bqkl.c().intValue();
        MessageIdType messageIdType = this.b;
        if (messageIdType == null || messageIdType.equals(bary.a)) {
            contentValues.putNull("message_id");
        } else {
            contentValues.put("message_id", Long.valueOf(bary.a(this.b)));
        }
        cklv cklvVar = this.c;
        if (cklvVar == null) {
            contentValues.putNull("reactions_data");
        } else {
            contentValues.put("reactions_data", cklvVar.toByteArray());
        }
        if (iIntValue >= 46020) {
            MessageIdType messageIdType2 = this.d;
            if (messageIdType2 == null || messageIdType2.equals(bary.a)) {
                contentValues.putNull("reacted_message_id");
            } else {
                contentValues.put("reacted_message_id", Long.valueOf(bary.a(this.d)));
            }
        }
        if (iIntValue >= 48000) {
            ckml ckmlVar = this.e;
            if (ckmlVar == null) {
                contentValues.putNull("reaction");
            } else {
                contentValues.put("reaction", Integer.valueOf(ckmlVar.a()));
            }
        }
        if (iIntValue >= 59060) {
            ckmb ckmbVar = this.f;
            if (ckmbVar == null) {
                contentValues.putNull("applied_reaction");
            } else {
                contentValues.put("applied_reaction", ckmbVar.toByteArray());
            }
        }
        if (iIntValue >= 59520) {
            ckmb ckmbVar2 = this.g;
            if (ckmbVar2 == null) {
                contentValues.putNull("animation_effect");
            } else {
                contentValues.put("animation_effect", ckmbVar2.toByteArray());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bqjz bqjzVar = (bqjz) ((bqjr) dqqjVar);
        aC();
        this.cN = bqjzVar.cV();
        if (bqjzVar.dj(0)) {
            this.a = bqjzVar.f();
            super.fN(0);
        }
        if (bqjzVar.dj(1)) {
            this.b = bqjzVar.g();
            super.fN(1);
        }
        if (bqjzVar.dj(2)) {
            this.c = bqjzVar.h();
            super.fN(2);
        }
        if (bqjzVar.dj(3)) {
            this.d = bqjzVar.c();
            super.fN(3);
        }
        if (bqjzVar.dj(4)) {
            this.e = bqjzVar.k();
            super.fN(4);
        }
        if (bqjzVar.dj(5)) {
            this.f = bqjzVar.j();
            super.fN(5);
        }
        if (bqjzVar.dj(6)) {
            this.g = bqjzVar.i();
            super.fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bqit)) {
            return false;
        }
        bqit bqitVar = (bqit) obj;
        return super.aE(bqitVar.cN) && this.a == bqitVar.a && Objects.equals(this.b, bqitVar.b) && Objects.equals(this.c, bqitVar.c) && Objects.equals(this.d, bqitVar.d) && this.e == bqitVar.e && Objects.equals(this.f, bqitVar.f) && Objects.equals(this.g, bqitVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "message_reactions", dqru.m(new String[]{"message_id", "reactions_data", "reacted_message_id", "reaction", "applied_reaction", "animation_effect"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void fN(int i) {
        super.fN(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "message_reactions";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), this.b, this.c, this.d, this.e, this.f, this.g, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bqir(this).get();
        cklv cklvVar = this.c;
        byte[] byteArray = cklvVar == null ? null : cklvVar.toByteArray();
        Object obj2 = new bqis(this).get();
        ckml ckmlVar = this.e;
        Object objValueOf = ckmlVar == null ? 0 : String.valueOf(ckmlVar.a());
        ckmb ckmbVar = this.f;
        byte[] byteArray2 = ckmbVar == null ? null : ckmbVar.toByteArray();
        ckmb ckmbVar2 = this.g;
        Object[] objArr = {obj, byteArray, obj2, objValueOf, byteArray2, ckmbVar2 != null ? ckmbVar2.toByteArray() : null};
        sb.append('(');
        for (int i = 0; i < 6; i++) {
            Object obj3 = objArr[i];
            if (obj3 instanceof Number) {
                sb.append(String.valueOf(obj3));
            } else if (obj3 instanceof String) {
                String str = (String) obj3;
                if (str.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str));
                } else {
                    list.add(obj3);
                    sb.append('?');
                }
            }
            sb.append(',');
        }
        sb.setLength(sb.length() - 1);
        sb.append(')');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final /* bridge */ /* synthetic */ Object j() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageIdType k() {
        aA(1, "message_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageIdType m() {
        aA(3, "reacted_message_id");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cklv n() {
        aA(2, "reactions_data");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ckmb o() {
        aA(5, "applied_reaction");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ckml p() {
        aA(4, "reaction");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void q(Long l) {
        if (l.longValue() >= 0) {
            this.a = l.longValue();
            super.fN(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void r(Long l) {
        if (l.longValue() >= 0) {
            this.a = l.longValue();
            super.fN(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s() {
        final dqsy dqsyVarB = bqkl.b();
        dqru.b(bqkl.b(), "message_reactions", this, new Function() { // from class: bqip
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(dqsyVarB.P("message_reactions", (dqst) obj));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Consumer() { // from class: bqiq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.q((Long) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "MessageReactionsTable -- REDACTED") : a();
    }
}
