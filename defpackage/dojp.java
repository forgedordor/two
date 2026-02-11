/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 */
import android.os.Parcel;
import android.os.Parcelable;
import com.google.protobuf.contrib.android.ProtoParsers;
import j$.time.Duration;
import j$.time.Instant;
import java.io.Serializable;
import java.util.Map;

public final class dojp
implements dojw,
dohq {
    public static final Parcelable.Creator<dojp> CREATOR = new dojo();
    public final dogg a;
    public final String b;
    public final String c;
    public final dltc d;
    public final Duration e;
    public final dqbw f;
    private final Map g;
    private final long h;
    private final Instant i;

    public dojp(dogg dogg2, String string, Map map, String string2, long l, Instant instant, dltc dltc2, Duration duration, dqbw dqbw2) {
        dogg2.getClass();
        string.getClass();
        instant.getClass();
        dltc2.getClass();
        duration.getClass();
        dqbw2.getClass();
        this.a = dogg2;
        this.b = string;
        this.g = map;
        this.c = string2;
        this.h = l;
        this.i = instant;
        this.d = dltc2;
        this.e = duration;
        this.f = dqbw2;
    }

    public /* synthetic */ dojp(dogg dogg2, String string, Map map, String string2, long l, Instant instant, dltc dltc2, Duration duration, dqbw dqbw2, int n) {
        if ((n & 0x100) != 0) {
            dqbw2 = dqbw.a;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            map = null;
        }
        this(dogg2, string, map, string2, l, instant, dltc2, duration, dqbw2);
    }

    public static /* synthetic */ dojp h(dojp dojp2, dqbw dqbw2) {
        return new dojp(dojp2.a, dojp2.b, dojp2.g, dojp2.c, dojp2.h, dojp2.i, dojp2.d, dojp2.e, dqbw2);
    }

    @Override
    public final long a() {
        return this.h;
    }

    @Override
    public final /* synthetic */ doig b() {
        return dojn.a(this);
    }

    @Override
    public final Instant c() {
        return this.i;
    }

    @Override
    public final String d() {
        return this.c;
    }

    public final int describeContents() {
        return 0;
    }

    @Override
    public final /* synthetic */ String e() {
        return dltj.b(this);
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof dojp)) {
            return false;
        }
        object = (dojp)object;
        if (!fdbq.f(this.a, ((dojp)object).a)) {
            return false;
        }
        if (!fdbq.f(this.b, ((dojp)object).b)) {
            return false;
        }
        if (!fdbq.f(this.g, ((dojp)object).g)) {
            return false;
        }
        if (!fdbq.f(this.c, ((dojp)object).c)) {
            return false;
        }
        if (this.h != ((dojp)object).h) {
            return false;
        }
        if (!fdbq.f(this.i, ((dojp)object).i)) {
            return false;
        }
        if (!fdbq.f(this.d, ((dojp)object).d)) {
            return false;
        }
        if (!fdbq.f(this.e, ((dojp)object).e)) {
            return false;
        }
        return fdbq.f(this.f, ((dojp)object).f);
    }

    @Override
    public final String f() {
        return this.b;
    }

    @Override
    public final dltc fo() {
        return this.d;
    }

    @Override
    public final /* synthetic */ String fq() {
        return ((Object)this).toString();
    }

    public final int hashCode() {
        int n2 = this.a.hashCode();
        int n3 = this.b.hashCode();
        Object object = this.g;
        int n4 = 0;
        int n5 = object == null ? 0 : object.hashCode();
        object = this.c;
        if (object != null) {
            n4 = ((String)object).hashCode();
        }
        long l = this.h;
        return (((((((n2 * 31 + n3) * 31 + n5) * 31 + n4) * 31 + (int)(l ^ l >>> 32)) * 31 + this.i.hashCode()) * 31 + this.d.hashCode()) * 31 + this.e.hashCode()) * 31 + this.f.hashCode();
    }

    @Override
    public final /* synthetic */ dogj l() {
        return this.a;
    }

    @Override
    public final /* synthetic */ doif m() {
        return dohn.a(this);
    }

    @Override
    public final /* synthetic */ doin n() {
        return doin.d;
    }

    @Override
    public final Map o() {
        return this.g;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("Audio(format=");
        stringBuilder.append(this.a);
        stringBuilder.append(", url=");
        stringBuilder.append(this.b);
        stringBuilder.append(", headers=");
        stringBuilder.append(this.g);
        stringBuilder.append(", displayName=");
        stringBuilder.append(this.c);
        stringBuilder.append(", sizeBytes=");
        stringBuilder.append(this.h);
        stringBuilder.append(", dateModified=");
        stringBuilder.append(this.i);
        stringBuilder.append(", source=");
        stringBuilder.append(this.d);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.e);
        stringBuilder.append(", voiceMetadata=");
        stringBuilder.append(this.f);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.getClass();
        parcel.writeParcelable((Parcelable)this.a, n2);
        parcel.writeString(this.b);
        Map map = this.g;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString((String)entry.getKey());
                parcel.writeString((String)entry.getValue());
            }
        }
        parcel.writeString(this.c);
        parcel.writeLong(this.h);
        parcel.writeSerializable((Serializable)this.i);
        parcel.writeParcelable((Parcelable)this.d, n2);
        parcel.writeSerializable((Serializable)this.e);
        ProtoParsers.h(parcel, this.f);
    }
}
