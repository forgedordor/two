package defpackage;

import android.util.Log;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.CRC32;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duug {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ByteBuffer a(Iterable iterable) {
        long serializedSize = 0;
        int i = 0;
        int i2 = 0;
        while (iterable.iterator().hasNext()) {
            serializedSize += ((evuh) r1.next()).getSerializedSize() + 12;
            i2++;
        }
        if (i2 == 0) {
            return ByteBuffer.allocate(0);
        }
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) serializedSize);
            byte[] bArrArray = byteBufferAllocate.array();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                evuh evuhVar = (evuh) it.next();
                int serializedSize2 = evuhVar.getSerializedSize();
                try {
                    byteBufferAllocate.putInt(serializedSize2);
                    int i3 = i + 4;
                    try {
                        boolean z = evrf.e;
                        evuhVar.writeTo(new evrc(bArrArray, i3, serializedSize2));
                    } catch (IOException e) {
                        Log.e("ProtoLiteUtil", "Exception while writing to buffer.", e);
                    }
                    try {
                        byteBufferAllocate.put(bArrArray, i3, serializedSize2);
                        int i4 = i3 + serializedSize2;
                        CRC32 crc32 = new CRC32();
                        crc32.update(bArrArray, i4 - serializedSize2, serializedSize2);
                        byteBufferAllocate.putLong(crc32.getValue());
                        i = i4 + 8;
                    } catch (BufferOverflowException e2) {
                        c(e2);
                        return null;
                    }
                } catch (BufferOverflowException e3) {
                    c(e3);
                    return null;
                }
            }
            byteBufferAllocate.rewind();
            return byteBufferAllocate;
        } catch (IllegalArgumentException e4) {
            Log.e("ProtoLiteUtil", String.format("Too big to serialize, %s", serializedSize > 1073741824 ? String.format(Locale.US, "%.2fGB", Double.valueOf(serializedSize / 1.073741824E9d)) : serializedSize > 1048576 ? String.format(Locale.US, "%.2fMB", Double.valueOf(serializedSize / 1048576.0d)) : serializedSize > 1024 ? String.format(Locale.US, "%.2fKB", Double.valueOf(serializedSize / 1024.0d)) : String.format(Locale.US, "%d Bytes", Long.valueOf(serializedSize))), e4);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1 A[LOOP:0: B:3:0x0017->B:29:0x00b1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(ByteBuffer byteBuffer, Class cls, evuo evuoVar) {
        Object objM;
        String string = cls.toString();
        int iLimit = byteBuffer.limit();
        ArrayList arrayList = new ArrayList((byteBuffer.limit() / 1000) + 1);
        while (byteBuffer.position() < iLimit) {
            try {
                int i = byteBuffer.getInt();
                if (i < 0) {
                    Log.e("ProtoLiteUtil", String.format("Invalid message size: %d. May have given the wrong message type: %s", Integer.valueOf(i), string));
                    return null;
                }
                if (iLimit < byteBuffer.position() + i + 8) {
                    Log.e("ProtoLiteUtil", String.format("Invalid message size: %d (buffer end is %d)", Integer.valueOf(i), Integer.valueOf(iLimit)));
                    return arrayList;
                }
                long j = byteBuffer.getLong(byteBuffer.position() + i);
                byte[] bArrArray = byteBuffer.array();
                int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                CRC32 crc32 = new CRC32();
                crc32.update(bArrArray, iArrayOffset, i);
                long value = crc32.getValue();
                if (value != j) {
                    Log.e("ProtoLiteUtil", String.format("Corrupt protobuf data, expected CRC: %d computed CRC: %d", Long.valueOf(j), Long.valueOf(value)));
                    return arrayList;
                }
                byte[] bArrArray2 = byteBuffer.array();
                int iArrayOffset2 = byteBuffer.arrayOffset() + byteBuffer.position();
                try {
                    evrr evrrVar = evrr.a;
                    evuq evuqVar = evuq.a;
                    try {
                        objM = evuoVar.m(bArrArray2, iArrayOffset2, i, evrr.a);
                    } catch (evtj e) {
                        e = e;
                        Log.e("ProtoLiteUtil", "Cannot deserialize message of type ".concat(cls.toString()), e);
                        objM = null;
                        if (objM != null) {
                        }
                    }
                } catch (evtj e2) {
                    e = e2;
                }
                if (objM != null) {
                    return null;
                }
                arrayList.add(objM);
                byteBuffer.position(byteBuffer.position() + i + 8);
            } catch (BufferUnderflowException e3) {
                Log.e("ProtoLiteUtil", String.format("Buffer underflow. May have given the wrong message type: %s", string), e3);
                return null;
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void c(BufferOverflowException bufferOverflowException) {
        Log.e("ProtoLiteUtil", "Buffer underflow. A message may have an invalid serialized form or has been concurrently modified.", bufferOverflowException);
    }
}
