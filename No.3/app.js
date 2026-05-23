//////////////////////     Read File function
function readFile(file) {
 return new Promise((resolve, reject) => {
 const reader = new FileReader();
 reader.onload = (event) => {
     const contents = event.target.result;
     const lines = contents.split('\n');
     const array = lines.map(line => line.trim().split(' ').map(Number));
      resolve(array);
    };
 //// Handeling errors
  reader.onerror = (event) => {
  reject(event.target.error);
  };
 //// Read the file
  reader.readAsText(file);
  });
}
/////////////////////     No.1 method for determinant "triangular" O(n^2)
function triangular(array) {
  for (let i = 1; i < array.length; i++) {
    for (let j = 0; j < i; j++) {

      let fac=array[i][j]*-1/array[j][j]
      for (let k = j; k < array.length; k++) {
        array[i][k]+=array[j][k]*fac         
      }      
    }
  }
  let det=1
  for (let i = 0; i < array.length; i++) {
    det*=array[i][i]
  }
  return det.toFixed(2)
}
/////////////////////     No.2 method for determinant "gaussian" O(n!)
function gaussian(array) {
  let x=0,m=0,det=0;

  if (array.length==1)
    return array[0]
  
  if(array.length==2)
    return (array[0][0]*array[1][1]-array[0][1]*array[1][0]).toFixed(2);
  
  for (let i = 0; i < array.length; i++) {
    const subarr=[]
  
    if (i%2!=0)m=-1;else m=1;

    for (let x = 0; x < array.length; x++) {
      const subArrRow=[];
      for (let y = 0; y < array[x].length; y++)
        if(x==0 || y==i){}else subArrRow.push(array[x][y]);

      if(subArrRow.length!=0)subarr.push(subArrRow)    
    }
    det+=gaussian(subarr)*m*array[0][i]
  }
  return det.toFixed(2)
}
/////////////////////     No.3 method for determinant "omid rezaifar" O(2^n)
function OmidMethod(array) {

  if(array.length==1){
    return array[0]
  }
  if(array.length==2){
    return (array[0][0]*array[1][1]-array[0][1]*array[1][0]).toFixed(2);
  }

  const subarr1=[]
  const subarr2=[]
  const subarr3=[]
  const subarr4=[]
  const subarr=[]

  for (let i = 0; i < array.length; i++) {
    const row1=[]
    const row2=[]
    const row3=[]
    const row4=[]
    const row5=[]
    for (let j = 0; j < array.length; j++) {
      if(i!=0 && j!=0 )row1.push(array[i][j])
      if(i!=0 && j!=array.length-1 )row2.push(array[i][j])
      if(i!=array.length-1 && j!=0 )row3.push(array[i][j])
      if(i!=array.length-1 && j!=array.length-1 )row4.push(array[i][j])
      if(i!=0 && j!=0 && i!=array.length-1 && j!=array.length-1 )row5.push(array[i][j]) 
    }
  if(row1.length!=0)subarr1.push(row1)
  if(row2.length!=0)subarr2.push(row2)
  if(row3.length!=0)subarr3.push(row3)
  if(row4.length!=0)subarr4.push(row4)
  if(row5.length!=0)subarr.push(row5)
}
return (((OmidMethod(subarr1)*OmidMethod(subarr4))-
(OmidMethod(subarr2)*OmidMethod(subarr3)))/OmidMethod(subarr)).toFixed(2);
}
const fileInput = document.getElementById('fileInput');
const readButton = document.getElementById('readButton');

readButton.addEventListener('click', async () => {
const file = fileInput.files[0];
  try {
    const array1 = await readFile(file);
    const array2 = await readFile(file);
    const array3 = await readFile(file);

    let s1="",s2="",s3="",start=0;
    if(array1.length!=array1[0].length) {
      document.getElementById('t').innerText=' matris is undefined'
      document.getElementById('g').innerText=''
      document.getElementById('o').innerText=''
    }
    else{

    start=performance.now()
    s1='triangular   method : '+triangular(array1)
    start=performance.now()-start;
    document.getElementById('t').innerHTML=s1+'  in '+start+' miliseconds <br><br>'
    
    start=performance.now()
    s2='gaussian     method : '+gaussian(array2)
    start=performance.now()-start;
    document.getElementById('g').innerHTML=s2+'  in '+start+' miliseconds <br><br>'
    
    start=performance.now()
    s3='omidrezaifar method : '+OmidMethod(array3)
    start=performance.now()-start;
    document.getElementById('o').innerHTML=s3+'  in '+start+' miliseconds <br><br>'
    }

  } catch (error) {
    console.error('Error reading the file:', error);
  }
})