import { useQuery } from "@tanstack/react-query";
import { getFreelancers } from "../api/freelancers";


export default function Home() {
  const { data: freelancers, isLoading } = useQuery({
    queryKey: ["freelancers"],
    queryFn: getFreelancers,
  });

  if (isLoading) return <p className="p-4 text-gray-600">Carregando...</p>;

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold mb-4">Freelancers disponíveis</h1>
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {freelancers?.map((f: any) => (
          <div key={f.id} className="border p-4 rounded-lg shadow-sm">
            <h2 className="text-xl font-semibold">{f.displayName}</h2>
            <p className="text-gray-500">{f.headline}</p>
            <p className="mt-2 text-sm">{f.bio}</p>
            <p className="mt-2 font-medium">
              💰 {f.hourlyRate} {f.currency}
            </p>
          </div>
        ))}
      </div>
    </div>
  );
}
