/*
 * This file is auto-generated.  DO NOT MODIFY.
 * Using: C:\Users\User\AppData\Local\Android\Sdk\build-tools\35.0.0\aidl.exe -pC:\Users\User\AppData\Local\Android\Sdk\platforms\android-34\framework.aidl -oC:\Users\User\StudioProjects\LedgerSync\app\build\generated\aidl_source_output_dir\debug\out -IC:\Users\User\StudioProjects\LedgerSync\app\src\main\aidl -IC:\Users\User\StudioProjects\LedgerSync\app\src\debug\aidl -dC:\Users\User\AppData\Local\Temp\aidl4300793094451985280.d C:\Users\User\StudioProjects\LedgerSync\app\src\main\aidl\com\example\channel\IEndpoint.aidl
 */
package com.example.channel;
public interface IEndpoint extends android.os.IInterface
{
  /** Default implementation for IEndpoint. */
  public static class Default implements com.example.channel.IEndpoint
  {
    @Override public void start() throws android.os.RemoteException
    {
    }
    @Override public void exchange() throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.example.channel.IEndpoint
  {
    /** Construct the stub at attach it to the interface. */
    @SuppressWarnings("this-escape")
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.example.channel.IEndpoint interface,
     * generating a proxy if needed.
     */
    public static com.example.channel.IEndpoint asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.example.channel.IEndpoint))) {
        return ((com.example.channel.IEndpoint)iin);
      }
      return new com.example.channel.IEndpoint.Stub.Proxy(obj);
    }
    @Override public android.os.IBinder asBinder()
    {
      return this;
    }
    @Override public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException
    {
      java.lang.String descriptor = DESCRIPTOR;
      if (code >= android.os.IBinder.FIRST_CALL_TRANSACTION && code <= android.os.IBinder.LAST_CALL_TRANSACTION) {
        data.enforceInterface(descriptor);
      }
      if (code == INTERFACE_TRANSACTION) {
        reply.writeString(descriptor);
        return true;
      }
      switch (code)
      {
        case TRANSACTION_start:
        {
          this.start();
          break;
        }
        case TRANSACTION_exchange:
        {
          this.exchange();
          reply.writeNoException();
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static class Proxy implements com.example.channel.IEndpoint
    {
      private android.os.IBinder mRemote;
      Proxy(android.os.IBinder remote)
      {
        mRemote = remote;
      }
      @Override public android.os.IBinder asBinder()
      {
        return mRemote;
      }
      public java.lang.String getInterfaceDescriptor()
      {
        return DESCRIPTOR;
      }
      @Override public void start() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_start, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      @Override public void exchange() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_exchange, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_start = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_exchange = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
  }
  /** @hide */
  public static final java.lang.String DESCRIPTOR = "com.example.channel.IEndpoint";
  public void start() throws android.os.RemoteException;
  public void exchange() throws android.os.RemoteException;
}
