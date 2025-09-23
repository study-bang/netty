// import { HelloServiceClient } from './js/hello_grpc_web_pb';
import proto from './js/hello_grpc_web_pb';
import { HelloRequest } from './js/hello_pb';

// const client = new HelloServiceClient('http://localhost:8080');
const client = new proto('http://localhost:8080');

document.getElementById('callBtn').addEventListener('click', () => {
  const req = new HelloRequest();
  req.setName('SangWoo');

  client.sayHello(req, {}, (err, resp) => {
    if (err) console.error(err);
    else alert(resp.getMessage());
  });
});
