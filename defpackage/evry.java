package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evry {
    public static final evry a = new evry(null);
    final evvf b = new evvb();
    public boolean c;
    public boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private evry() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int a(evwh evwhVar, int i, Object obj) {
        int iU = evrf.U(i);
        if (evwhVar == evwh.GROUP) {
            evth.f((evuh) obj);
            iU += iU;
        }
        return iU + b(evwhVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int b(evwh evwhVar, Object obj) {
        evwh evwhVar2 = evwh.DOUBLE;
        evwi evwiVar = evwi.INT;
        switch (evwhVar) {
            case DOUBLE:
                ((Double) obj).doubleValue();
                boolean z = evrf.e;
                return 8;
            case FLOAT:
                ((Float) obj).floatValue();
                boolean z2 = evrf.e;
                return 4;
            case INT64:
                return evrf.Y(((Long) obj).longValue());
            case UINT64:
                return evrf.Y(((Long) obj).longValue());
            case INT32:
                return evrf.G(((Integer) obj).intValue());
            case FIXED64:
                ((Long) obj).longValue();
                boolean z3 = evrf.e;
                return 8;
            case FIXED32:
                ((Integer) obj).intValue();
                boolean z4 = evrf.e;
                return 4;
            case BOOL:
                ((Boolean) obj).booleanValue();
                boolean z5 = evrf.e;
                return 1;
            case STRING:
                return obj instanceof evqs ? evrf.C((evqs) obj) : evrf.T((String) obj);
            case GROUP:
                boolean z6 = evrf.e;
                return ((evuh) obj).getSerializedSize();
            case MESSAGE:
                return obj instanceof evto ? evrf.J((evto) obj) : evrf.L((evuh) obj);
            case BYTES:
                if (obj instanceof evqs) {
                    return evrf.C((evqs) obj);
                }
                boolean z7 = evrf.e;
                return evrf.K(((byte[]) obj).length);
            case UINT32:
                return evrf.W(((Integer) obj).intValue());
            case ENUM:
                return obj instanceof evst ? evrf.G(((evst) obj).a()) : evrf.G(((Integer) obj).intValue());
            case SFIXED32:
                ((Integer) obj).intValue();
                boolean z8 = evrf.e;
                return 4;
            case SFIXED64:
                ((Long) obj).longValue();
                boolean z9 = evrf.e;
                return 8;
            case SINT32:
                return evrf.P(((Integer) obj).intValue());
            case SINT64:
                return evrf.R(((Long) obj).longValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void h(evrf evrfVar, evwh evwhVar, int i, Object obj) {
        if (evwhVar == evwh.GROUP) {
            evuh evuhVar = (evuh) obj;
            evth.f(evuhVar);
            evrfVar.u(i, 3);
            evrfVar.ai(evuhVar);
            evrfVar.u(i, 4);
            return;
        }
        evrfVar.u(i, evwhVar.t);
        evwi evwiVar = evwi.INT;
        switch (evwhVar) {
            case DOUBLE:
                evrfVar.af(((Double) obj).doubleValue());
                break;
            case FLOAT:
                evrfVar.ah(((Float) obj).floatValue());
                break;
            case INT64:
                evrfVar.y(((Long) obj).longValue());
                break;
            case UINT64:
                evrfVar.y(((Long) obj).longValue());
                break;
            case INT32:
                evrfVar.n(((Integer) obj).intValue());
                break;
            case FIXED64:
                evrfVar.l(((Long) obj).longValue());
                break;
            case FIXED32:
                evrfVar.j(((Integer) obj).intValue());
                break;
            case BOOL:
                evrfVar.ax(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case STRING:
                if (!(obj instanceof evqs)) {
                    evrfVar.t((String) obj);
                    break;
                } else {
                    evrfVar.aA((evqs) obj);
                    break;
                }
            case GROUP:
                evrfVar.ai((evuh) obj);
                break;
            case MESSAGE:
                evrfVar.p((evuh) obj);
                break;
            case BYTES:
                if (!(obj instanceof evqs)) {
                    byte[] bArr = (byte[]) obj;
                    evrfVar.z(bArr, bArr.length);
                    break;
                } else {
                    evrfVar.aA((evqs) obj);
                    break;
                }
            case UINT32:
                evrfVar.w(((Integer) obj).intValue());
                break;
            case ENUM:
                if (!(obj instanceof evst)) {
                    evrfVar.n(((Integer) obj).intValue());
                    break;
                } else {
                    evrfVar.n(((evst) obj).a());
                    break;
                }
            case SFIXED32:
                evrfVar.j(((Integer) obj).intValue());
                break;
            case SFIXED64:
                evrfVar.l(((Long) obj).longValue());
                break;
            case SINT32:
                evrfVar.ak(((Integer) obj).intValue());
                break;
            case SINT64:
                evrfVar.am(((Long) obj).longValue());
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int k(evsk evskVar, Object obj) {
        evwh evwhVar = evskVar.c;
        int i = evskVar.b;
        if (!evskVar.d) {
            return a(evwhVar, i, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i2 = 0;
        if (!evskVar.e) {
            int iA = 0;
            while (i2 < size) {
                iA += a(evwhVar, i, list.get(i2));
                i2++;
            }
            return iA;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iB = 0;
        while (i2 < size) {
            iB += b(evwhVar, list.get(i2));
            i2++;
        }
        return evrf.U(i) + iB + evrf.W(iB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Object p(Object obj) {
        if (obj instanceof evum) {
            return ((evum) obj).a();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean q(Map.Entry entry) {
        evsk evskVar = (evsk) entry.getKey();
        if (evskVar.a() != evwi.MESSAGE) {
            return true;
        }
        if (!evskVar.d) {
            return r(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!r(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean r(Object obj) {
        if (obj instanceof evui) {
            return ((evui) obj).isInitialized();
        }
        if (obj instanceof evto) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void s(evsk evskVar, Object obj) {
        boolean z;
        evth.d(obj);
        evwh evwhVar = evwh.DOUBLE;
        evwi evwiVar = evwi.INT;
        evwi evwiVar2 = evskVar.c.s;
        switch (evwiVar2) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof evqs) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof evst)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof evuh) || (obj instanceof evto)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(evskVar.b), evwiVar2, obj.getClass().getName()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(Map.Entry entry) {
        int iV;
        int iU;
        evsk evskVar = (evsk) entry.getKey();
        Object value = entry.getValue();
        if (evskVar.a() != evwi.MESSAGE || evskVar.d || evskVar.e) {
            return k(evskVar, value);
        }
        if (value instanceof evto) {
            int i = ((evsk) entry.getKey()).b;
            int iU2 = evrf.U(1);
            iV = iU2 + iU2 + evrf.V(2, i);
            iU = evrf.I(3, (evto) value);
        } else {
            int i2 = ((evsk) entry.getKey()).b;
            int iU3 = evrf.U(1);
            iV = iU3 + iU3 + evrf.V(2, i2);
            iU = evrf.U(3) + evrf.L((evuh) value);
        }
        return iV + iU;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final evry clone() {
        evry evryVar = new evry();
        evvf evvfVar = this.b;
        int i = evvfVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            evvc evvcVar = (evvc) evvfVar.d(i2);
            evryVar.n((evsk) evvcVar.a, evvcVar.b);
        }
        for (Map.Entry entry : evvfVar.a()) {
            evryVar.n((evsk) entry.getKey(), entry.getValue());
        }
        evryVar.d = this.d;
        return evryVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Iterator e() {
        return i() ? Collections.emptyIterator() : this.d ? new evtn(this.b.entrySet().iterator()) : this.b.entrySet().iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof evry) {
            return this.b.equals(((evry) obj).b);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        if (this.c) {
            return;
        }
        evvf evvfVar = this.b;
        int i = evvfVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((evvc) evvfVar.d(i2)).b;
            if (obj instanceof evsn) {
                ((evsn) obj).makeImmutable();
            }
        }
        Iterator it = evvfVar.a().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof evsn) {
                ((evsn) value).makeImmutable();
            }
        }
        if (!evvfVar.d) {
            for (int i3 = 0; i3 < evvfVar.b; i3++) {
                Map.Entry entryD = evvfVar.d(i3);
                evvc evvcVar = (evvc) entryD;
                if (((evsk) evvcVar.a).d) {
                    entryD.setValue(DesugarCollections.unmodifiableList((List) evvcVar.b));
                }
            }
            for (Map.Entry entry : evvfVar.a()) {
                if (((evsk) entry.getKey()).d) {
                    entry.setValue(DesugarCollections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!evvfVar.d) {
            evvfVar.c = evvfVar.c.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(evvfVar.c);
            evvfVar.e = evvfVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(evvfVar.e);
            evvfVar.d = true;
        }
        this.c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Map.Entry entry) {
        evsk evskVar = (evsk) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof evto;
        if (evskVar.d) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objL = l(evskVar);
            List list = (List) value;
            int size = list.size();
            if (objL == null) {
                objL = new ArrayList(size);
            }
            List list2 = (List) objL;
            for (int i = 0; i < size; i++) {
                list2.add(p(list.get(i)));
            }
            this.b.put(evskVar, objL);
            return;
        }
        if (evskVar.a() != evwi.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.b.put(evskVar, p(value));
            return;
        }
        Object objL2 = l(evskVar);
        if (objL2 == null) {
            this.b.put(evskVar, p(value));
            if (z) {
                this.d = true;
                return;
            }
            return;
        }
        if (z) {
            throw null;
        }
        if (objL2 instanceof evum) {
            throw new UnsupportedOperationException();
        }
        this.b.put(evskVar, ((evsf) ((evuh) objL2).toBuilder()).mergeFrom((evsf) ((evuh) value)).build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean i() {
        return this.b.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j() {
        evvf evvfVar = this.b;
        int i = evvfVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (!q(evvfVar.d(i2))) {
                return false;
            }
        }
        Iterator it = evvfVar.a().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object l(evsk evskVar) {
        Object obj = this.b.get(evskVar);
        if (!(obj instanceof evto)) {
            return obj;
        }
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(evsk evskVar, Object obj) {
        List arrayList;
        if (!evskVar.d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        s(evskVar, obj);
        Object objL = l(evskVar);
        if (objL == null) {
            arrayList = new ArrayList();
            this.b.put(evskVar, arrayList);
        } else {
            arrayList = (List) objL;
        }
        arrayList.add(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(evsk evskVar, Object obj) {
        if (!evskVar.d) {
            s(evskVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                s(evskVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof evto) {
            this.d = true;
        }
        this.b.put(evskVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o(evsk evskVar) {
        if (evskVar.d) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.b.get(evskVar) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private evry(byte[] bArr) {
        f();
        f();
    }
}
